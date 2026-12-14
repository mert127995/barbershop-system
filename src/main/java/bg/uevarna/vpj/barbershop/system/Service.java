package bg.uevarna.vpj.barbershop.system;

public class Service {
    private int id;
    private String name;
    private double price;
    private int durationMin;
    private String imageName;

    public Service(int id, String name, double price, int durationMin, String imageName) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.durationMin = durationMin;
        this.imageName = imageName;
    }

    public Service(String name, double price, int durationMin, String imageName) {
        this(0, name, price, durationMin, imageName);
    }

    public int getId() 
    { return id; }
    public void setId(int id)
    { this.id = id; }
    

    public String getName() 
    { return name; }
    public void setName(String name) 
    { this.name = name; }

    public double getPrice() 
    { return price; }
    public void setPrice(double price) 
    { this.price = price; }

    public int getDurationMin() 
    { return durationMin; }
    public void setDurationMin(int durationMin) 
    { this.durationMin = durationMin; }

    public String getImageName() 
    { return imageName; }
    public void setImageName(String imageName)
    { this.imageName = imageName; }

    @Override
    public String toString() {
        return name + " (" + String.format("%.2f", price) + " лв. / " + durationMin + " мин.)";
    }
}
