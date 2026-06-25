// Encapslulation
class Demo{
    private int age;
    private String name;

    public void data(int age,String name,Demo obj){
        // System.out.println(age);
        // System.out.println(name);

        obj.age=age;
        obj.name=name;
    }
    public void display(){
        System.out.println(age+" :  "+name);
    }
    
       
}
class Practice1{
    public static void main(String ar[]){

       Demo d1=new Demo();
       d1.data(23,"ram",d1);
       d1.display();

       Demo d2=new Demo();
       d2.data(25,"Umesh",d2);
       d2.display();

       
        
    

        
    }
}