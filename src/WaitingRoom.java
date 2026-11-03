import java.util.LinkedList;
import java.util.Queue;
public class WaitingRoom {
    private final Queue<Patient> patients;
    private final int capacity;
    private boolean closed =false;
    public WaitingRoom(int capacity){
        if(capacity<=0){
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.capacity=capacity;
        this.patients=new LinkedList<>();

    }
    public synchronized void addpatient(Patient patient)throws InterruptedException{
        while(patients.size()>=capacity && !closed){
            System.out.println("the waiting room is full,patient must wait");
            wait();
        }if(closed) return;
        patients.add(patient);
        System.out.println("patient is added to the  waiting room");
        notifyAll();
    }
    public synchronized Patient getnextpatient()throws InterruptedException{
        while(patients.isEmpty()&& !closed){System.out.println("no patients ,so doctor is waiting ");
            wait();

        }
        if(patients.isEmpty() && closed){return null;}
        Patient patient=patients.remove();
        notifyAll();
        return patient;
    }
    public synchronized void returnpatient(Patient patient)throws InterruptedException{
        while(patients.size()>=capacity && !closed){ System.out.println("the waiting room is full,patient must wait");
            wait();
        }if(closed)return;
        patients.add(patient);
        System.out.println("patient is returned to the waiting room");
        notifyAll();
    }
    public synchronized int getpatientcount(){
        return patients.size();
    }
    public synchronized boolean full(){
        return patients.size()>=capacity;
    }
    public synchronized void close(){closed = true;
    notifyAll();}
}
