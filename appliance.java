// PowerType
public enum PowerType {
    AC220,
    AC110,
    ACCUMULATOR
}

// Category
public enum Category {
    BIG,
    SMALL
}

// User
import java.util.Objects;

public class User {
    private long id;
    private String name;
    private String email;
    private String password;

    public User() {
    }

    public User(long id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id && Objects.equals(name, user.name) && 
               Objects.equals(email, user.email) && Objects.equals(password, user.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, password);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name=" + (name != null ? "'" + name + "'" : null) + 
               ", email=" + (email != null ? "'" + email + "'" : null) + 
               ", password=" + (password != null ? "'" + password + "'" : null) + "}";
    }
}

// Employee
import java.util.Objects;

public class Employee extends User {
    private String department;

    public Employee() {
        super();
    }

    public Employee(long id, String name, String email, String password, String department) {
        super(id, name, email, password);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Employee employee = (Employee) o;
        return Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), department);
    }

    @Override
    public String toString() {
        return "Employee{id=" + getId() + ", name=" + (getName() != null ? "'" + getName() + "'" : null) + 
               ", email=" + (getEmail() != null ? "'" + getEmail() + "'" : null) + 
               ", password=" + (getPassword() != null ? "'" + getPassword() + "'" : null) + 
               ", department=" + (department != null ? "'" + department + "'" : null) + "}";
    }
}

// Client
import java.util.Objects;

public class Client extends User {
    private String card;

    public Client() {
        super();
    }

    public Client(long id, String name, String email, String password, String card) {
        super(id, name, email, password);
        this.card = card;
    }

    public String getCard() {
        return card;
    }

    public void setCard(String card) {
        this.card = card;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Client client = (Client) o;
        return Objects.equals(card, client.card);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), card);
    }

    @Override
    public String toString() {
        return "Client{id=" + getId() + ", name=" + (getName() != null ? "'" + getName() + "'" : null) + 
               ", email=" + (getEmail() != null ? "'" + getEmail() + "'" : null) + 
               ", password=" + (getPassword() != null ? "'" + getPassword() + "'" : null) + 
               ", card=" + (card != null ? "'" + card + "'" : null) + "}";
    }
}

// Manufac
import java.util.Objects;

public class Manufacturer {
    private long id;
    private String name;

    public Manufacturer() {
    }

    public Manufacturer(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Manufacturer that = (Manufacturer) o;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Manufacturer{id=" + id + ", name=" + (name != null ? "'" + name + "'" : null) + "}";
    }
}

// Appliance
import java.util.Objects;

public class Appliance {
    private long id;
    private String name;
    private Category category;
    private String model;
    private Manufacturer manufacturer;
    private PowerType powerType;
    private String characteristic;
    private String description;
    private int power;

    public Appliance() {
    }

    public Appliance(long id, String name, Category category, String model, 
                     Manufacturer manufacturer, PowerType powerType, 
                     String characteristic, String description, int power) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.model = model;
        this.manufacturer = manufacturer;
        this.powerType = powerType;
        this.characteristic = characteristic;
        this.description = description;
        this.power = power;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public PowerType getPowerType() {
        return powerType;
    }

    public void setPowerType(PowerType powerType) {
        this.powerType = powerType;
    }

    public String getCharacteristic() {
        return characteristic;
    }

    public void setCharacteristic(String characteristic) {
        this.characteristic = characteristic;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appliance appliance = (Appliance) o;
        return id == appliance.id && power == appliance.power && 
               Objects.equals(name, appliance.name) && category == appliance.category && 
               Objects.equals(model, appliance.model) && 
               Objects.equals(manufacturer, appliance.manufacturer) && 
               powerType == appliance.powerType && 
               Objects.equals(characteristic, appliance.characteristic) && 
               Objects.equals(description, appliance.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, category, model, manufacturer, powerType, 
                          characteristic, description, power);
    }

    @Override
    public String toString() {
        return "Appliance{id=" + id + ", name=" + (name != null ? "'" + name + "'" : null) + 
               ", category=" + category + ", model=" + (model != null ? "'" + model + "'" : null) + 
               ", manufacturer=" + manufacturer + ", powerType=" + powerType + 
               ", characteristic=" + (characteristic != null ? "'" + characteristic + "'" : null) + 
               ", description=" + (description != null ? "'" + description + "'" : null) + 
               ", power=" + power + "}";
    }
}

// Order
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Order {
    private long id;
    private Client client;
    private Employee employee;
    private Map<Appliance, BigDecimal> appliances;

    public Order() {
        this.appliances = new HashMap<>();
    }

    public Order(long id, Client client, Employee employee, Map<Appliance, BigDecimal> appliances) {
        this.id = id;
        this.client = client;
        this.employee = employee;
        this.appliances = appliances != null ? new HashMap<>(appliances) : new HashMap<>();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Map<Appliance, BigDecimal> getAppliances() {
        return appliances;
    }

    public void setAppliances(Map<Appliance, BigDecimal> appliances) {
        this.appliances = appliances;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return id == order.id && Objects.equals(client, order.client) && 
               Objects.equals(employee, order.employee) && 
               Objects.equals(appliances, order.appliances);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, client, employee, appliances);
    }

    @Override
    public String toString() {
        String appliancesStr = appliances != null ? 
            "[" + appliances.entrySet().stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining(", ")) + "]" : null;
        
        return "Order{id=" + id + ", client=" + client + ", employee=" + employee + 
               ", appliances=" + appliancesStr + "}";
    }
}

// Add
public interface Add {
    void addClient(Client client);
    void addEmployee(Employee employee);
    void addAppliance(Appliance appliance);
    void addOrder(Order order);
    void addManufacturer(Manufacturer manufacturer);
}

// Find
import java.util.List;

public interface Find {
    Manufacturer findManufacturerById(long id);
    Manufacturer findManufacturerByName(String name);
    List<Order> findOrderByEmployee(Employee employee);
    Order findCheapestOrder();
    Order findMostExpensiveOrder();
}

// Sort
import java.util.List;

public interface Sort {
    List<Manufacturer> sortManufacturersByName();
    List<Order> sortOrderByClientId();
    List<Appliance> sortAppliancesByCategory();
    List<Order> sortOrderByAmount();
}

// Shop
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Shop implements Add, Find, Sort {
    private Set<Client> clients;
    private Set<Employee> employees;
    private Set<Appliance> appliances;
    private Set<Manufacturer> manufacturers;
    private Set<Order> orders;

    public Shop() {
        this.clients = new HashSet<>();
        this.employees = new HashSet<>();
        this.appliances = new HashSet<>();
        this.manufacturers = new HashSet<>();
        this.orders = new HashSet<>();
    }

    public Shop(Set<Client> clients, Set<Employee> employees, Set<Appliance> appliances, 
                Set<Manufacturer> manufacturers, Set<Order> orders) {
        this.clients = clients != null ? new HashSet<>(clients) : new HashSet<>();
        this.employees = employees != null ? new HashSet<>(employees) : new HashSet<>();
        this.appliances = appliances != null ? new HashSet<>(appliances) : new HashSet<>();
        this.manufacturers = manufacturers != null ? new HashSet<>(manufacturers) : new HashSet<>();
        this.orders = orders != null ? new HashSet<>(orders) : new HashSet<>();
    }

    public Set<Client> getClients() {
        return clients;
    }

    public void setClients(Set<Client> clients) {
        this.clients = clients;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Set<Employee> employees) {
        this.employees = employees;
    }

    public Set<Appliance> getAppliances() {
        return appliances;
    }

    public void setAppliances(Set<Appliance> appliances) {
        this.appliances = appliances;
    }

    public Set<Manufacturer> getManufacturers() {
        return manufacturers;
    }

    public void setManufacturers(Set<Manufacturer> manufacturers) {
        this.manufacturers = manufacturers;
    }

    public Set<Order> getOrders() {
        return orders;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }

    @Override
    public void addClient(Client client) {
        clients.add(client);
    }

    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    @Override
    public void addAppliance(Appliance appliance) {
        appliances.add(appliance);
    }

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public void addManufacturer(Manufacturer manufacturer) {
        manufacturers.add(manufacturer);
    }

    @Override
    public Manufacturer findManufacturerById(long id) {
        return manufacturers.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Manufacturer with id=" + id + " was not found"));
    }

    @Override
    public Manufacturer findManufacturerByName(String name) {
        return manufacturers.stream()
                .filter(m -> Objects.equals(m.getName(), name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Manufacturer with name=" + name + " was not found"));
    }

    @Override
    public List<Order> findOrderByEmployee(Employee employee) {
        return orders.stream()
                .filter(o -> Objects.equals(o.getEmployee(), employee))
                .collect(Collectors.toList());
    }

    @Override
    public Order findCheapestOrder() {
        return orders.stream()
                .min(Comparator.comparing(this::calculateOrderTotal))
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public Order findMostExpensiveOrder() {
        return orders.stream()
                .max(Comparator.comparing(this::calculateOrderTotal))
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<Manufacturer> sortManufacturersByName() {
        return manufacturers.stream()
                .sorted(Comparator.comparing(Manufacturer::getName, 
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> sortOrderByClientId() {
        return orders.stream()
                .sorted(Comparator.comparing(o -> o.getClient() != null ? o.getClient().getId() : 0L))
                .collect(Collectors.toList());
    }

    @Override
    public List<Appliance> sortAppliancesByCategory() {
        return appliances.stream()
                .sorted(Comparator.comparing(Appliance::getCategory, 
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> sortOrderByAmount() {
        return orders.stream()
                .sorted(Comparator.comparing(o -> o.getAppliances() != null ? o.getAppliances().size() : 0))
                .collect(Collectors.toList());
    }

    private BigDecimal calculateOrderTotal(Order order) {
        if (order.getAppliances() == null) {
            return BigDecimal.ZERO;
        }
        return order.getAppliances().values().stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}