package functionality;

public class upi implements  payment{

    @Override
    public void pay() {
          System.out.println("payment gate way");
    }

    public boolean isSucess()
    {
         return true;
    }
}
