# ER-Simulation
classic Producer–Consumer Problem using the Bounded Buffer pattern to simulate a busy Hospital Emergency Room (ER).

current architecture design

ER-Simulation/
├── src/
│   ├── Hospital.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Semaphore.java
│   ├── WaitingRoom.java
│   └── TreatmentRooms.java
└── README.txt

documentation:

Maya: responsible for hospital class

initial version:
handles three inputs and rejects texts and numbers less than 1.
implemented ->
input reading and validation logic.
- method1: readPositiveInt reads an integer greater than zero.
- method2: readNonNegativeInt accepts zero as input for patient as it could equal zero.
- main for aking for input and validating it.
----------------------------------------------------------------

Person 2 — Semaphore.java and TreatmentRooms.java

Implement a custom semaphore based on the lab material.	[Assignment]
Add a timed acquire method that returns false if the resource isn't available within the specified time.	[Assignment]
Use a 3-second timeout when a doctor tries to acquire a treatment room.	[Assignment]
Ensure there are exactly two treatment rooms shared by all doctors.	[Assignment]
Implement room acquisition and release safely.	[Both] The resource must be synchronized; the exact method design is your choice.
Prevent race conditions and deadlocks.	[Assignment]
Choose constructor arguments and public method names.	[Implementation choice]

Person 5 — WaitingRoom.java

Implement a bounded buffer with the capacity specified by the user.	[Assignment]
Allow patients to wait outside when the waiting room is full.	[Assignment]
Allow patients to enter when a seat becomes available.	[Assignment]
Allow doctors to take patients from the waiting room.	[Assignment]
Support putting patients back into the waiting room after a timeout.	[Both] Returning patients is required; the exact queueing implementation is your choice.
Use producer–consumer synchronization and semaphores appropriately.	[Assignment]
Use a FIFO queue to preserve arrival order.	[Implementation choice] A natural bounded-buffer design, consistent with the sample output, but FIFO isn't explicitly stated as a separate requirement.
Decide how doctors wait when the queue is empty.	[Implementation choice] The assignment requires doctors to remain idle until a patient is available, but doesn't prescribe the exact mechanism.

Person 3 — Patient.java

Represent a patient and implement their arrival.	[Assignment]
Handle waiting outside if the waiting room is full.	[Assignment]
Handle entering the waiting room.	[Assignment]
Give each patient an identifier, such as P1, P2, etc.	[Implementation choice] The sample output uses these identifiers.
Coordinate the patient's lifecycle with the doctor and waiting-room classes.	[Both] The interactions are required, but their exact method calls are a design choice.
Print or report when the patient leaves after treatment.	[Assignment] The required output includes patients leaving the hospital; the class responsible for printing it is a design choice.
Decide whether Patient extends Thread or implements Runnable.	[Implementation choice]

Person 4 — Doctor.java

Remain idle until a patient becomes available.	[Assignment]
Take one patient from the waiting room and become assigned to them.	[Assignment]
Attempt to acquire a treatment room within 3 seconds.	[Assignment]
Return the patient to the waiting room if acquisition fails.	[Assignment]
Treat the patient if acquisition succeeds.	[Assignment]
Simulate treatment for a random period.	[Assignment]
Finish treatment and release the treatment room.	[Assignment]
Become available for another patient.	[Assignment]
Decide how to stop safely when no further work remains.	[Implementation choice] The doctor must finish correctly, but the PDF doesn't prescribe a shutdown protocol.
Decide how to handle interruption or a failed requeue operation.	[Implementation choice] This is defensive logic needed to keep the synchronization correct.

Person 1 (Hospital.java)

Read the waiting-room capacity, doctor count, and patient count.	[Assignment]
Validate input and reject invalid values.	[Implementation choice] (done)
Create the requested doctors and patients.	[Assignment]
Create and connect the shared resources.	[Both] Shared resources are required; creating them in Hospital is our chosen architecture.
Start the doctor and patient threads.	[Implementation choice] Necessary for our thread-based design, although the PDF doesn't dictate the exact startup sequence.
Coordinate the end of patient arrivals and doctor shutdown.	[Implementation choice] Needed to make the simulation terminate safely.
Wait for threads to finish using join() or an equivalent mechanism.	[Implementation choice] The assignment requires correct synchronization, not specifically join().
Ensure all required events are displayed.	[Assignment] The PDF explicitly assigns displaying simulation events to Hospital.
Decide whether logging is centralized in Hospital or performed by other classes.	[Implementation choice] Either design can work if the required events are displayed correctly.
Print All patients have been treated. and Simulation completed. after successful completion.	[Both] These exact messages appear in the sample output; ensuring they print at the correct time is necessary for correct behavior.