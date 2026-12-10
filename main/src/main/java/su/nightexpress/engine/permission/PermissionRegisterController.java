package su.nightexpress.engine.permission;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.StartupComponent;

@NullMarked
public class PermissionRegisterController implements StartupComponent {

    private final PermissionRegistry  registry;
    private final PermissionRegistrar registrar;
    private final List<String>        ownedNodes;

    public PermissionRegisterController(PermissionRegistry registry, PermissionRegistrar registrar) {
        this.registry = registry;
        this.registrar = registrar;
        this.ownedNodes = new ArrayList<>();
    }

    @Override
    public void start() {
        List<PermissionNode> nodes = this.registry.bake();
        for (PermissionNode node : nodes) {
            if (this.registrar.register(node)) {
                this.ownedNodes.add(node.name());
            }
        }
    }

    @Override
    public void shutdown() {
        for (int i = this.ownedNodes.size() - 1; i >= 0; i--) {
            this.registrar.unregister(this.ownedNodes.get(i));
        }
        this.ownedNodes.clear();
        this.registry.unbake();
    }
}
