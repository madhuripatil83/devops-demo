public class Display {

 String message;    ///variable

public String getMessage(){                //method 1
      return message;
}

public void setMessage(String newMsg){        //method2
 
       message = newMsg;
}

}



class Message {

   public void print(){

       System.out.println("Hello");
  }
}