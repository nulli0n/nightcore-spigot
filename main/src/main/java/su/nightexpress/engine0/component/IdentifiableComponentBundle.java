package su.nightexpress.engine0.component;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.id.Identifiable;
import su.nightexpress.engine0.id.Identifier;

@NullMarked
public class IdentifiableComponentBundle extends ComponentBundle implements Identifiable {

    private final Identifier id;

    public IdentifiableComponentBundle(Identifier id) {
        super();
        this.id = id;
    }

    @Override
    public Identifier getId() {
        return this.id;
    }
}