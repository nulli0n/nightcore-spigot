package su.nightexpress.engine.plugin;

import java.nio.file.Path;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface PluginPaths extends PluginAPI {

    Path root();

    Path config();

    Path locale();

    Path menus();

    Path objects();

    default Path objectDir(String name) {
        return this.objects().resolve(name);
    }

    default Path resolve(String first, String... more) {
        return this.root().resolve(Path.of(first, more));
    }
}