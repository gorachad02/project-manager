CREATE EXTENSION pg_trgm;

CREATE TABLE projects (
    id              BIGINT PRIMARY KEY,
    title           VARCHAR(200) NOT NULL,
    description     TEXT NOT NULL,
    created_by      VARCHAR(150) NOT NULL,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    version         BIGINT DEFAULT 0 NOT NULL
);

CREATE INDEX idx_projects_title_tgram ON projects USING gin(LOWER(title) gin_trgm_ops);
CREATE INDEX idx_projects_created_at ON projects(created_at);

CREATE TABLE project_tasks (
    id              BIGINT PRIMARY KEY,
    project_id      BIGINT NOT NULL,
    title           VARCHAR(100) NOT NULL,
    description     TEXT NOT NULL,
    progress        VARCHAR(50) NOT NULL,
    task_group      VARCHAR(50) NOT NULL,
    assignees       VARCHAR(200)[],
    created_by      VARCHAR(150) NOT NULL,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    version         BIGINT DEFAULT 0 NOT NULL,

    UNIQUE (project_id, title),

    CONSTRAINT project_tasks_project_id FOREIGN KEY (project_id) REFERENCES projects(id)
);

CREATE INDEX idx_project_tasks_created_at on project_tasks(created_at);

CREATE TABLE task_issues (
    id                   BIGINT       PRIMARY KEY,
    project_id           BIGINT       NOT NULL,
    task_id              BIGINT NOT NULL,
    type                 VARCHAR(50)  NOT NULL,
    title                VARCHAR(500) NOT NULL,
    description          TEXT,
    status               VARCHAR(50)  NOT NULL DEFAULT 'open',
    priority             VARCHAR(50)  NOT NULL DEFAULT 'normal',
    issued_by            VARCHAR(150) NOT NULL,
    created_at           TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at           TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    version              BIGINT DEFAULT 0 NOT NULL,

    CONSTRAINT fk_task_issues_project_id    FOREIGN KEY (project_id) REFERENCES projects(id)
);

CREATE INDEX idx_task_issues_created_at on task_issues(created_at);

CREATE TABLE comments (
    id              BIGINT PRIMARY KEY,
    issue_id       BIGINT NOT NULL,
    user_id        VARCHAR(150) NOT NULL,
    message         TEXT NOT NULL,
    tagged_users    VARCHAR(150)[],
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    version         BIGINT DEFAULT 0 NOT NULL,

    CONSTRAINT comments_issue_id FOREIGN KEY (issue_id) REFERENCES task_issues(id)
);

CREATE INDEX idx_comments_created_at on task_issues(created_at);