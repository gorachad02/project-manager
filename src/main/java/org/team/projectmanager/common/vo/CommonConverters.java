package org.team.projectmanager.common.vo;

import java.util.List;
import org.jspecify.annotations.NonNull;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.data.convert.WritingConverter;

public class CommonConverters {

    public static List<Converter<?, ?>> getConverters() {
        return List.of(
                IdWriter.INSTANCE,
                UserIdReader.INSTANCE,
                UserIdWriter.INSTANCE,
                TitleWriter.INSTANCE
        );
    }

    @WritingConverter
    public enum IdWriter implements Converter<DomainId, Long> {
        INSTANCE;

        @Override
        public Long convert(DomainId source) {
            return source.value();
        }
    }

    @WritingConverter
    public enum UserIdWriter implements Converter<UserId, String> {
        INSTANCE;

        @Override
        public String convert(UserId source) {
            return source.value();
        }
    }

    @ReadingConverter
    public enum UserIdReader implements Converter<String, UserId> {
        INSTANCE;

        @Override
        public UserId convert(@NonNull String source) {
            return new UserId(source);
        }
    }

    @WritingConverter
    public enum TitleWriter implements Converter<Title, String> {
        INSTANCE;

        @Override
        public String convert(Title source) {
            return source.value();
        }
    }

}
