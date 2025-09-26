public class Phone {
    private String name;
    private String phone;
    private String email;

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public void display() {
        System.out.println("Name: " + name + ", Phone: " + phone + ", Email: " + email);
    }

    public boolean matches(String keyword) {
        return name.equalsIgnoreCase(keyword)
                || name.equalsIgnoreCase(keyword)
                || email.equalsIgnoreCase(keyword);
    }
}
