package edusol;

public class Address {

    private  int houseNo;
    private String city;
    private  int pin_code;


  public  Address(int houseNo, String city, int pin_code){
      this.houseNo=houseNo;
      this.city=city;
      this.pin_code=pin_code;
  }

    @Override
    public String toString() {
        return "Address{" +
                "houseNo=" + houseNo +
                ", city='" + city + '\'' +
                ", pin_code=" + pin_code +
                '}';
    }
}
