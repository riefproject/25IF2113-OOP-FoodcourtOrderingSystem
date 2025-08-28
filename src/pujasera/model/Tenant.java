package pujasera.model;

import java.util.*;

public class Tenant {
    private final String id;
    private String name;
    private final List<MenuItem> menuItems = new ArrayList<>();

    public Tenant(String id, String name) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID Wajib diisi");
        this.id = id; this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void addMenuItem(MenuItem item) {
        Objects.requireNonNull(item);
        if (menuItems.stream().anyMatch(m -> m.getCode().equals(item.getCode())))
            throw new IllegalArgumentException("Terdapat duplikasi pada menu code");
        menuItems.add(item);
    }

    public Optional<MenuItem> findMenuItemByCode(String code) {
        return menuItems.stream().filter(
                m -> m.getCode().equalsIgnoreCase(code)
              ).findFirst();
    }

    public Optional<MenuItem> findMenuItemByName(String name) {
        return menuItems.stream().filter(
                m -> m.getName().equalsIgnoreCase(name)
        ).findFirst();
    }

    public List<MenuItem> getMenuItems() {
        return Collections.unmodifiableList(menuItems);
    }
}
