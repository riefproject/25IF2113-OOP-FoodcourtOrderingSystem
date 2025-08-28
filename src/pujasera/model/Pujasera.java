package pujasera.model;

import java.util.*;

public class Pujasera {
    private final String name;
    private final String address;
    private final List<Tenant> tenants = new ArrayList<>();

    public Pujasera(String name, String address) {
        this.name = name; this.address = address;
    }
    public void addTenant(Tenant t) {
        tenants.add(Objects.requireNonNull(t));
    }
    public List<Tenant> getTenants() {
        return Collections.unmodifiableList(tenants);
    }

    public Optional<Tenant> findTenantById(String id) {
        return tenants.stream().filter(t -> t.getId()
                               .equalsIgnoreCase(id)).findFirst();
    }
    public Optional<Tenant> findTenantByName(String name) {
        return tenants.stream().filter(t -> t.getName()
                               .equalsIgnoreCase(name)).findFirst();
    }
}
