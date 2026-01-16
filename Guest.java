public class Guest {
    private static int g_ID = 0;

    private int id;
    private String name;
    private final String ID_number;
    private String phone_number;

    public Guest(String name,
                 String ID_number, String phone_number) {
        this.id = ++g_ID;

        this.name = name;
        this.ID_number = ID_number;
        this.phone_number = phone_number;
    }

    public String getName() {
        return name;
    }
    public String getID_number() {
        return ID_number;
    }
    public String getPhone_number() {
        return phone_number;
    }
    public int getId() {
        return id;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
    public void setName(String name) {
        this.name = name;
    }

}
