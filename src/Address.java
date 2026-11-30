class Address {
    private final String city;
    private final String street;
    private final int house;
    private final int floor;

//для хешмапа, чтобы не было дубликатов, нужно переопределить equals и hashCode
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + street.hashCode();
        result = 31 * result + house;
        result = 31 * result + floor;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Address address = (Address) obj;
        return house == address.house &&
                floor == address.floor &&
                city.equals(address.city) &&
                street.equals(address.street);
    }
    // конструктор класса
    public Address(String city, String street, int house, int floor) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.floor = floor;
    }
    // геттеры для полей класса
    public String getCity() {
        return city;
    }
    public String getStreet() {
        return street;
    }
    public int getHouse() {
        return house;
    }
    public int getFloor() {
        return floor;
    }
}
