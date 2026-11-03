package su.nightexpress.engine0.locale.codec;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedDialogBody;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.util.StringUtil;

@NullMarked
public class LocalizedDialogBodyCodec implements ConfigCodec<LocalizedDialogBody> {

    public static final LocalizedDialogBodyCodec INSTANCE = new LocalizedDialogBodyCodec();

    @Override
    public LocalizedDialogBody read(FileConfig config, String path) throws CodecReadException {
        String content = config.get(path, ConfigCodecs.STRING);
        if (content == null) {
            List<String> contentList = config.get(path, ConfigCodecs.STRING_LIST);
            if (contentList != null && !contentList.isEmpty()) {
                content = String.join("\n", contentList);
            }
        }

        if (content == null) {
            throw new CodecReadException("Content is missing.");
        }

        return new LocalizedDialogBody(content);
    }

    @Override
    public void write(FileConfig config, String path, LocalizedDialogBody value) {
        List<String> list = new ArrayList<>();
        StringUtil.splitDelimiters(value.content(), list::add);

        config.set(path, list);
    }
}
