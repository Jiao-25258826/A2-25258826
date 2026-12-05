import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demonstration class for the PROG2004 Assessment 2 theme park system.
 *
 * <p>The {@code main} method acts as a short, scripted simulation standing in
 * for real users and staff. It creates objects and exercises their behaviour
 * in eight independent segments (Part 1 to Part 8), printing every result to
 * the console. Normal cases and refusal / error cases are both shown.</p>
 *
 * <h2>Submission details</h2>
 * <ul>
 *     <li>Name: Jiao</li>
 *     <li>SCU account: 25258826</li>
 *     <li>GitHub repository link: https://github.com/Jiao-25258826/A2-25258826</li>
 *     <li>Demonstration video link (SCU OneDrive share): https://scuonline-my.sharepoint.com/:v:/g/personal/c_jiao_11_student_scu_edu_au/IQAymHGbbTE4Qbuz8St7zikiAR9p2cyGQE5jboQBe9rBgII?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=emtbct</li>
 * </ul>
 *
 * <p>GenAI declaration: I acknowledge that I have used Generative AI tools
 * to complete this assessment in accordance with the conditions outlined in
 * the Assessment Brief. I used Doubao to research ideas, assist with learning
 * the course concepts, and assist with debugging my code.</p>
 */
public class AssignmentTwo {

    /**
     * Runs the eight demonstration segments in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        part1People();
        part2Sites();
        part3WaitingLine();
        part4History();
        part5Operating();
        part6Resort();
        part7BackupRestore();
        part8Concurrency();
    }

    // ==================================================================
    // Part 1 - Modelling the park's people
    // ==================================================================

    /**
     * Creates staff and visitors, prints all their details, and shows that
     * visitors can be ordered by age.
     */
    private static void part1People() {
        printHeader("PART 1 - CrewMember and visitors");

        CrewMember alice = new CrewMember("101", "Felix Grant", 38, "Senior Operator");
        CrewMember ben = new CrewMember("102", "Nora Quinn", 27, "Stage Presenter");
        System.out.println(alice);
        System.out.println(ben);
        System.out.println();

        List<Guest> visitors = new ArrayList<>();
        visitors.add(new Guest("501", "Clara Bennett", 10, "Junior"));
        visitors.add(new Guest("502", "Derek Marsh", 31, "Regular"));
        visitors.add(new Guest("503", "Beatrice Cole", 67, "Platinum"));
        visitors.add(new Guest("504", "June Whitfield", 7, "Junior"));

        System.out.println("Guests before sorting:");
        for (Guest visitor : visitors) {
            System.out.println("  " + visitor);
        }

        Collections.sort(visitors);
        System.out.println("\nGuests sorted by age (youngest first):");
        for (Guest visitor : visitors) {
            System.out.println("  " + visitor);
        }
        System.out.println();
    }

    // ==================================================================
    // Part 2 - Modelling the park's attractions
    // ==================================================================

    /**
     * Creates a ride, a show and a toilet; assigns and removes an operator;
     * has a staff member inspect the ride and the toilet, recording the outcome
     * and showing the item is closed during the inspection.
     */
    private static void part2Sites() {
        printHeader("PART 2 - Sites and inspectable items");

        CrewMember inspector = new CrewMember("103", "Victor Hale", 44, "Safety Inspector");
        ThrillRide coaster = new ThrillRide("R101", "Thunderclap Coaster", 4);
        StageShow magicStageShow = new StageShow("S201", "Crystal Globe Stage", 6, "Illusion");
        Restroom toilet = new Restroom("T301", "Courtyard Restroom");

        System.out.println(coaster);
        System.out.println(magicStageShow);
        System.out.println(toilet);
        System.out.println();

        // Assign and then remove an operator.
        CrewMember operator = new CrewMember("101", "Felix Grant", 38, "Senior Operator");
        System.out.println(coaster.assignOperator(operator));
        System.out.println(coaster.removeOperator());
        System.out.println();

        // Inspect a ride and a toilet through the shared InspectableItem contract.
        System.out.println(inspector.performInspection(coaster, "Passed - all safety checks OK"));
        System.out.println(inspector.performInspection(toilet, "Passed - clean and stocked"));
        System.out.println();

        System.out.println("After inspection:");
        System.out.println(coaster);
        System.out.println(toilet);
        System.out.println();
    }

    // ==================================================================
    // Part 3 - The waiting line
    // ==================================================================

    /**
     * Adds several visitors to an attraction's line, displays the line, removes
     * the next visitor to be served, and displays the line again.
     */
    private static void part3WaitingLine() {
        printHeader("PART 3 - Waiting line");

        ThrillRide ride = new ThrillRide("R102", "Whitewater Gulch", 3);
        ride.assignOperator(new CrewMember("101", "Felix Grant", 38, "Crew Operator"));

        ride.addToQueue(new Guest("501", "Clara Bennett", 10, "Junior"));
        ride.addToQueue(new Guest("502", "Derek Marsh", 31, "Regular"));
        ride.addToQueue(new Guest("503", "Beatrice Cole", 67, "Platinum"));
        ride.displayWaitingLine();

        System.out.println();
        ride.removeNextGuest();
        ride.displayWaitingLine();
        System.out.println();
    }

    // ==================================================================
    // Part 4 - The visit history
    // ==================================================================

    /**
     * Records several visitors in the history, checks whether a given visitor
     * appears, reports the count, and displays the history in both orders.
     */
    private static void part4History() {
        printHeader("PART 4 - Visit history");

        StageShow show = new StageShow("S202", "Big Top Circus", 5, "Circus");

        Guest jane = new Guest("502", "Derek Marsh", 31, "Regular");
        Guest john = new Guest("501", "Clara Bennett", 10, "Junior");
        Guest sarah = new Guest("504", "June Whitfield", 7, "Junior");
        Guest mike = new Guest("503", "Beatrice Cole", 67, "Platinum");

        show.recordServed(jane);
        show.recordServed(john);
        show.recordServed(sarah);
        show.recordServed(jane); // repeat visit by the same visitor

        System.out.println("Is Jane already served? " + show.hasServed(jane));
        System.out.println("Is Mike already served? " + show.hasServed(mike));
        System.out.println("Total served entries: " + show.servedCount());
        System.out.println();

        show.displayHistory();
        System.out.println();
        show.displayHistoryByAge();
        System.out.println();
        show.displayHistoryByNameThenMembership();
        System.out.println();
    }

    // ==================================================================
    // Part 5 - Operating an attraction
    // ==================================================================

    /**
     * Sets up rides and shows, assigns an operator and waiting visitors, runs
     * cycles, and shows the waiting line, history and cycle count before and
     * after. Includes a ride refusing on an empty queue or while closed for
     * inspection, and a show going ahead to an empty house.
     */
    private static void part5Operating() {
        printHeader("PART 5 - Operating attractions");

        CrewMember rideOperator = new CrewMember("101", "Felix Grant", 38, "Crew Operator");
        CrewMember showOperator = new CrewMember("102", "Nora Quinn", 27, "Stage Presenter");

        ThrillRide coaster = new ThrillRide("R101", "Thunderclap Coaster", 2);
        StageShow magicStageShow = new StageShow("S201", "Crystal Globe Stage", 4, "Illusion");
        coaster.assignOperator(rideOperator);
        magicStageShow.assignOperator(showOperator);

        coaster.addToQueue(new Guest("501", "Clara Bennett", 10, "Junior"));
        coaster.addToQueue(new Guest("502", "Derek Marsh", 31, "Regular"));
        coaster.addToQueue(new Guest("503", "Beatrice Cole", 67, "Platinum"));
        magicStageShow.addToQueue(new Guest("504", "June Whitfield", 7, "Junior"));

        System.out.println("--- Before any cycle ---");
        coaster.displayWaitingLine();
        coaster.displayHistory();
        System.out.println("Coaster cycles: " + coaster.getCyclesRun());
        System.out.println();

        System.out.println("--- Running cycles ---");
        System.out.println(coaster.runCycle());
        System.out.println(magicStageShow.runCycle());
        System.out.println(coaster.runCycle());
        System.out.println();

        System.out.println("--- After cycles ---");
        coaster.displayWaitingLine();
        coaster.displayHistory();
        System.out.println("Coaster cycles: " + coaster.getCyclesRun());
        System.out.println("Magic show cycles: " + magicStageShow.getCyclesRun());
        System.out.println();

        System.out.println("--- Refusal and empty-house cases ---");
        // The coaster queue is now empty: a ride refuses to run.
        System.out.println(coaster.runCycle());

        // Close the ride for inspection: it refuses while closed.
        coaster.closeForInspection();
        System.out.println("Coaster closed for inspection? " + coaster.isClosedForInspection());
        System.out.println(coaster.runCycle());
        coaster.reopenAfterInspection();

        // A show runs even when nobody is waiting (empty house still counts).
        StageShow emptyStageShow = new StageShow("S203", "Shadow String Puppet Show", 4, "Marionette");
        emptyStageShow.assignOperator(showOperator);
        System.out.println(emptyStageShow.runCycle());
        System.out.println();
    }

    // ==================================================================
    // Part 6 - Managing the park
    // ==================================================================

    /**
     * Registers several attractions of different kinds, looks one up by ID,
     * reports each attraction's visitor count, and reports the number of
     * distinct visitors across the park.
     */
    private static void part6Resort() {
        printHeader("PART 6 - Managing the park");

        Resort park = new Resort();

        CrewMember op1 = new CrewMember("101", "Felix Grant", 38, "Crew Operator");
        CrewMember op2 = new CrewMember("102", "Nora Quinn", 27, "Stage Presenter");

        ThrillRide coaster = new ThrillRide("R101", "Thunderclap Coaster", 2);
        StageShow magicStageShow = new StageShow("S201", "Crystal Globe Stage", 4, "Illusion");
        ThrillRide flume = new ThrillRide("R102", "Whitewater Gulch", 3);
        coaster.assignOperator(op1);
        magicStageShow.assignOperator(op2);
        flume.assignOperator(op1);

        System.out.println(park.registerSite(coaster));
        System.out.println(park.registerSite(magicStageShow));
        System.out.println(park.registerSite(flume));
        System.out.println();

        // One visitor attends two attractions; a second visitor repeats the coaster.
        Guest jane = new Guest("502", "Derek Marsh", 31, "Regular");
        Guest john = new Guest("501", "Clara Bennett", 10, "Junior");
        Guest mike = new Guest("503", "Beatrice Cole", 67, "Platinum");
        coaster.recordServed(jane);
        coaster.recordServed(john);
        coaster.recordServed(jane); // repeat on the same attraction = another seat
        magicStageShow.recordServed(jane);
        flume.recordServed(mike);

        Site lookedUp = park.findById("S201");
        System.out.println("Looked up by ID S201: "
                + (lookedUp == null ? "not found" : lookedUp.getName()));
        System.out.println();

        park.reportSeatsServed();
        System.out.println("Distinct visitors admitted across the park: "
                + park.distinctAdmittedCount());
        System.out.println();
    }

    // ==================================================================
    // Part 7 - Backing up and restoring the park
    // ==================================================================

    /**
     * Builds a park with several attractions (each with waiting and served
     * visitors), saves it to storage, loads it into a fresh park and confirms
     * the attractions, operators and visitor details match. Also checks that
     * the program survives a missing or corrupted file.
     */
    private static void part7BackupRestore() {
        printHeader("PART 7 - Backup and restore");

        Resort original = new Resort();
        CrewMember op1 = new CrewMember("101", "Felix Grant", 38, "Crew Operator");
        CrewMember op2 = new CrewMember("102", "Nora Quinn", 27, "Stage Presenter");

        ThrillRide coaster = new ThrillRide("R101", "Thunderclap Coaster", 2);
        StageShow magicStageShow = new StageShow("S201", "Crystal Globe Stage", 4, "Illusion");
        coaster.assignOperator(op1);
        magicStageShow.assignOperator(op2);
        original.registerSite(coaster);
        original.registerSite(magicStageShow);

        coaster.addToQueue(new Guest("501", "Clara Bennett", 10, "Junior"));
        coaster.addToQueue(new Guest("502", "Derek Marsh", 31, "Regular"));
        coaster.recordServed(new Guest("503", "Beatrice Cole", 67, "Platinum"));
        magicStageShow.addToQueue(new Guest("504", "June Whitfield", 7, "Junior"));
        magicStageShow.recordServed(new Guest("502", "Derek Marsh", 31, "Regular"));

        String backupFile = "park_backup.txt";
        ResortBackup backup = new ResortBackup();
        System.out.println(backup.saveToFile(original, backupFile));

        Resort restored = backup.loadFromFile(backupFile);
        System.out.println();
        compareResorts(original, restored);
        System.out.println();

        // A missing file must be reported gracefully, not crash the program.
        System.out.println("--- Missing file case ---");
        backup.loadFromFile("missing_backup.txt");
        System.out.println();

        // A corrupted file with a malformed line must skip the bad line and keep
        // the rest of the data.
        System.out.println("--- Corrupted file case ---");
        writeCorruptFile("corrupt_backup.txt");
        Resort corrupted = backup.loadFromFile("corrupt_backup.txt");
        System.out.println("Sites recovered from corrupted file: "
                + corrupted.getSites().size());
        System.out.println();
    }

    /**
     * Compares the original and restored parks and prints whether their
     * operators, queue sizes and history sizes match.
     *
     * @param original park before backup
     * @param restored park loaded from storage
     */
    private static void compareResorts(Resort original, Resort restored) {
        System.out.println("Comparing original and restored park:");
        for (Site source : original.getSites()) {
            Site copy = restored.findById(source.getId());
            if (copy == null) {
                System.out.println("  MISMATCH: " + source.getName() + " was not restored.");
                continue;
            }
            boolean operatorMatch = sameOperator(source, copy);
            boolean queueMatch = source.getWaitingLine().size() == copy.getWaitingLine().size();
            boolean historyMatch = source.getServedHistory().size() == copy.getServedHistory().size();
            System.out.println("  " + source.getKind() + " \"" + source.getName() + "\": "
                    + "operator=" + (operatorMatch ? "match" : "MISMATCH")
                    + ", queue=" + source.getWaitingLine().size() + "/" + copy.getWaitingLine().size()
                    + ", history=" + source.getServedHistory().size() + "/" + copy.getServedHistory().size()
                    + " -> " + (operatorMatch && queueMatch && historyMatch ? "MATCH" : "MISMATCH"));
        }
    }

    /**
     * Checks whether two attractions have the same operator name.
     *
     * @param a first attraction
     * @param b second attraction
     * @return {@code true} if operators match (or both are unassigned)
     */
    private static boolean sameOperator(Site a, Site b) {
        CrewMember opA = a.getOperator();
        CrewMember opB = b.getOperator();
        if (opA == null && opB == null) {
            return true;
        }
        return opA != null && opB != null && opA.equals(opB);
    }

    /**
     * Writes a small backup file that contains one well-formed attraction line
     * and two malformed lines, to demonstrate graceful recovery.
     *
     * @param filePath destination file path
     */
    private static void writeCorruptFile(String filePath) {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(
                new java.io.FileWriter(filePath))) {
            writer.write("ATTR,RIDE,R901,Broken Coaster,2,1,109,Test CrewMember,30,Technician,");
            writer.newLine();
            writer.write("THIS LINE IS MALFORMED AND SHOULD BE SKIPPED");
            writer.newLine();
            writer.write("ATTR,SHOW,"); // too few fields
            writer.newLine();
        } catch (java.io.IOException e) {
            System.out.println("WARNING: Could not write corrupt file: " + e.getMessage());
        }
    }

    // ==================================================================
    // Part 8 - Running the park concurrently
    // ==================================================================

    /**
     * Runs several attractions at the same time with a thread pool, and keeps a
     * single park-wide total of visitors served. Waited until all attractions
     * have finished before reporting the final total.
     */
    private static void part8Concurrency() {
        printHeader("PART 8 - Running the park concurrently");

        Resort park = new Resort();
        CrewMember op1 = new CrewMember("101", "Felix Grant", 38, "Crew Operator");
        CrewMember op2 = new CrewMember("102", "Nora Quinn", 27, "Stage Presenter");

        ThrillRide coaster = new ThrillRide("R101", "Thunderclap Coaster", 3);
        StageShow magicStageShow = new StageShow("S201", "Crystal Globe Stage", 3, "Illusion");
        coaster.assignOperator(op1);
        magicStageShow.assignOperator(op2);
        park.registerSite(coaster);
        park.registerSite(magicStageShow);

        coaster.addToQueue(new Guest("501", "Clara Bennett", 10, "Junior"));
        coaster.addToQueue(new Guest("502", "Derek Marsh", 31, "Regular"));
        coaster.addToQueue(new Guest("503", "Beatrice Cole", 67, "Platinum"));
        coaster.addToQueue(new Guest("504", "June Whitfield", 7, "Junior"));
        coaster.addToQueue(new Guest("505", "Oscar Ridge", 23, "Regular"));
        magicStageShow.addToQueue(new Guest("506", "Hazel Moss", 17, "Regular"));
        magicStageShow.addToQueue(new Guest("507", "Glenn Barrett", 39, "Platinum"));
        magicStageShow.addToQueue(new Guest("508", "Fern Duvall", 29, "Regular"));
        magicStageShow.addToQueue(new Guest("509", "Sid Thorpe", 8, "Junior"));

        ExecutorService pool = Executors.newFixedThreadPool(2);

        // Each worker runs its attraction cycle by cycle until the queue settles,
        // adding the number served in each cycle to the shared park-wide total.
        pool.submit(new Runnable() {
            @Override
            public void run() {
                runSiteCycles(park, coaster, 5);
            }
        });
        pool.submit(new Runnable() {
            @Override
            public void run() {
                runSiteCycles(park, magicStageShow, 5);
            }
        });

        pool.shutdown();
        try {
            // Wait until every worker has finished before reading the total.
            boolean finished = pool.awaitTermination(10, TimeUnit.SECONDS);
            System.out.println("All workers finished: " + finished);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("WARNING: Concurrency demonstration was interrupted.");
        }

        int expected = 0;
        for (Site attraction : park.getSites()) {
            expected += attraction.servedCount();
        }
        System.out.println("Resort-wide total served (concurrent counter): " + park.getTotalServed());
        System.out.println("Sum of per-attraction served counts: " + expected);
        System.out.println("Counter matches per-attraction totals: "
                + (park.getTotalServed() == expected));
        System.out.println();
    }

    /**
     * Runs up to {@code maxCycles} cycles on one attraction and adds each
     * cycle's served visitors to the park-wide total.
     *
     * @param park       park holding the shared total
     * @param attraction attraction to operate
     * @param maxCycles  maximum cycles to attempt
     */
    private static void runSiteCycles(Resort park, Site attraction, int maxCycles) {
        for (int i = 0; i < maxCycles; i++) {
            int before = attraction.servedCount();
            String result = attraction.runCycle();
            int served = attraction.servedCount() - before;
            park.addToTotal(served);
            System.out.println("[" + Thread.currentThread().getName() + "] " + result);
        }
    }

    /**
     * Prints a section header line for readable console output.
     *
     * @param title header text
     */
    private static void printHeader(String title) {
        System.out.println("=== " + title + " ===");
    }
}



