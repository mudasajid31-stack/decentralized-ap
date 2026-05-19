package hotelmanagementsystem.entity;

public class Customer {
   
    private String nidNum;
    private String customerName;
    private String age;
    private String roomNum; 

   
    public Customer(String nidNum, String customerName, String age, String roomNum) {
        this.nidNum = nidNum; 
        this.customerName = customerName; 
        this.age = age; 
        this.roomNum = roomNum; 
    }

   
    public String getNidNum() {
        return nidNum;
    }

   
    public String getCustomerName() {
        return customerName; 
    }

  
    public String getAge() {
        return age;
        }

   
    public String getRoomNum() {
        return roomNum; 
    }

   
    public void setNidNum(String nidNum) {
        this.nidNum = nidNum;
    }

    
    public void setCustomerName(String customerName) {
        this.customerName = customerName; 
    }

    public void setAge(String age) {
        this.age = age; 
    }

    
    public void setRoomNum(String roomNum) {
        this.roomNum = roomNum; 
    }

   
    public String toLine() {
        
        return nidNum + "," + customerName + "," + age + "," + roomNum;
    }

   
    public static Customer fromLine(String line) {
                if (line == null)
            return null;

       
        String[] data = line.split(",", -1);

       
        if (data.length != 4)
            return null;
       
        return new Customer(data[0], data[1], data[2], data[3]);
    }

    
    public Object[] toRow() {
        
        return new Object[] { nidNum, customerName, age, roomNum };
    }
}