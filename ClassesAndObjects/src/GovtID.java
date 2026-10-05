public class GovtID {
    final String name;
    final int age;
    final String city;

    public GovtID(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GovtID{");
        sb.append("name='").append(name).append('\'');
        sb.append(", age=").append(age);
        sb.append(", city='").append(city).append('\'');
        sb.append('}');
        return sb.toString();
    }

    public static void main(String[] args) {
        GovtID gid = new GovtID("Ankit",20,"Durgapur");
        System.out.println(gid);
    }
}
