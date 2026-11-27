import java.util.*;

class PetrolPump
{
public  synchronized void rifillCar(String carName)
{
  

  IO.println(carName+" started refilling...");
  
  try {
     Thread.sleep(3000);  
  } 
  catch(Exception e)
   {
    e.printStackTrace();
  }

  IO.println(carName+" completed refilling!");
}

}

class Car  implements  Runnable
{
String name;
PetrolPump petrolPump;

public Car( String name , PetrolPump petrolPump)
{
  this.name = name;
  this.petrolPump= petrolPump;
}
public void run()
{
  petrolPump.rifillCar(name);
}

}

public class PetrolPumpSimulation  {
    public static void main(String[] args) throws InterruptedException
    {
      PetrolPump p1 = new PetrolPump();

      Car [] car = {new Car("Ford",p1),new Car("Nexon",p1),new Car("Maruti",p1)};

for(int i=0;i<car.length; i++)
{
  Thread thread=new Thread(car[i]);
  thread.start();
  thread.join();
}
     
    }
}
