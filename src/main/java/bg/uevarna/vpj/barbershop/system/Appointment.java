package bg.uevarna.vpj.barbershop.system;

public class Appointment {
    private int id;
    private String clientName;
    private String clientPhone;
    private String barberName;
    private int serviceId;
    private String serviceName;
    private String appointmentDate;
    private String status;

    public Appointment(int id, String clientName, String clientPhone, String barberName,
                       int serviceId, String serviceName, String appointmentDate, String status) {
        this.id = id;
        this.clientName = clientName;
        this.clientPhone = clientPhone;
        this.barberName = barberName;
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.appointmentDate = appointmentDate;
        this.status = status;
    }

    public Appointment(String clientName, String clientPhone, String barberName,
                       int serviceId, String appointmentDate, String status) {
        this(0, clientName, clientPhone, barberName, serviceId, "", appointmentDate, status);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public String getClientPhone() { return clientPhone; }
    public void setClientPhone(String clientPhone) { this.clientPhone = clientPhone; }

    public String getBarberName() { return barberName; }
    public void setBarberName(String barberName) { this.barberName = barberName; }

    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
