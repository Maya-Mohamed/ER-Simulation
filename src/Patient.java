public class Patient extends Thread{

    private String name;
    private WaitingRoom waitingRoom;

    Patient(String name , WaitingRoom waitingRoom){
        this.name = name;
        this.waitingRoom = waitingRoom;
    }

    public String getname(){
        return name;
    }

    @Override
    public void run(){

        System.out.println(name + " arrived");

        try {
            waitingRoom.addpatient(this);
        }
        catch (InterruptedException e) {
            System.out.println(name + " was interrupted.");
            Thread.currentThread().interrupt();
        }

    }


}
