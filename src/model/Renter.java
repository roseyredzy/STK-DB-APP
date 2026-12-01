package model;

/**
 * Renter is a class representation of a Renter record in the
 * DBRental database. This just stores attribute data as a model for
 * the MVC framework, no SQL queries processed.
 */
public class Renter {
    private int renter_id;
    private String renter_name;
    private String email;
    private String contact_number;
    private String payment_type;
    private String license_number;
    private String license_type;

    // constructor w/o ID for new renters aw yea
    public Renter(
        String name, String email, String contact,
        String paymentType, String licenseNumber, String licenseType
    ) {
        this.renter_name = name;
        this.email = email;
        this.contact_number = contact;
        this.payment_type = paymentType;
        this.license_number = licenseNumber;
        this.license_type = licenseType;
    }

    // constructor for existing renters in DB
    public Renter(
        int id, String name, String email, String contact,
        String paymentType, String licenseNumber, String licenseType
    ) {
        this(name, email, contact, paymentType, licenseNumber, licenseType);
        this.renter_id = id;
    }

    // getters
    public int get_id() { return this.renter_id; }
    public String get_name() { return this.renter_name; }
    public String get_email() { return this.email; }
    public String get_contact() { return this.contact_number; }
    public String get_payment_type() { return this.payment_type; }
    public String get_license_number() { return this.license_number; }
    public String get_license_type() { return this.license_type; }

    // setters
    public void set_id(int id) { this.renter_id = id; }
    public void set_name(String name) { this.renter_name = name; }
    public void set_email(String email) { this.email = email; }
    public void set_contact(String contact) { this.contact_number = contact; }
    public void set_payment_type(String type) { this.payment_type = type; }
    public void set_license_number(String num) { this.license_number = num; }
    public void set_license_type(String type) { this.license_type = type; }
}
