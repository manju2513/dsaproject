import java.util.*;

/* Linked List for Near Miss Reports */
class Node {
    String location;
    Node next;

    Node(String location) {
        this.location = location;
        next = null;
    }
}

class NearMissList {

    Node head;

    void insert(String location) {

        Node newNode = new Node(location);

        if (head == null)
            head = newNode;
        else {

            Node temp = head;

            while (temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }
    }

    void display() {

        Node temp = head;

        while (temp != null) {
            System.out.println("Near Miss Zone: " + temp.location);
            temp = temp.next;
        }
    }
}


/* Searching and Sorting */
class SearchSort {

    static void bubbleSort(int arr[]) {

        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    static int binarySearch(int arr[], int key) {

        int l = 0, r = arr.length - 1;

        while (l <= r) {

            int mid = (l + r) / 2;

            if (arr[mid] == key)
                return mid;

            if (arr[mid] < key)
                l = mid + 1;
            else
                r = mid - 1;
        }

        return -1;
    }
}


/* Stack for Emergency Alert System */
class AlertStack {

    Stack<String> alerts = new Stack<>();

    void addAlert(String alert) {

        alerts.push(alert);
        System.out.println("Alert added: " + alert);
    }

    void showRecentAlert() {

        if (alerts.isEmpty())
            System.out.println("No alerts available.");

        else
            System.out.println("Most recent alert: " + alerts.peek());
    }

    void displayAllAlerts() {

        if (alerts.isEmpty()) {
            System.out.println("No alert history.");
            return;
        }

        System.out.println("Alert History (Latest First):");

        Stack<String> temp = new Stack<>();

        while (!alerts.isEmpty()) {
            String alert = alerts.pop();
            System.out.println(alert);
            temp.push(alert);
        }

        while (!temp.isEmpty())
            alerts.push(temp.pop());
    }
}


/* Queue for Emergency Requests */
class EmergencyQueue {

    Queue<String> queue = new LinkedList<>();

    void addRequest(String location) {

        queue.add(location);
        System.out.println("Emergency request added for: " + location);
    }

    void handleRequest() {

        if (queue.isEmpty())
            System.out.println("No emergency requests.");

        else
            System.out.println("Handling emergency at: " + queue.poll());
    }
}


/* Priority Queue for Accident Severity */
class AccidentPriority {

    PriorityQueue<Integer> severityQueue =
            new PriorityQueue<>(Collections.reverseOrder());

    void addAccident(int severity) {

        severityQueue.add(severity);
    }

    void handleAccident() {

        if (severityQueue.isEmpty())
            System.out.println("No accident records.");

        else
            System.out.println("Highest severity accident level: "
                    + severityQueue.poll());
    }
}


/* Hashing for Accident Zones */
class AccidentHash {

    HashMap<String, Integer> accidentZones = new HashMap<>();

    void addZone(String location, int reports) {

        accidentZones.put(location, reports);
    }

    void displayZones() {

        for (String key : accidentZones.keySet())
            System.out.println(key + " -> Reports: "
                    + accidentZones.get(key));
    }
}


/* Main Program */
public class RoadSafetyHub {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        NearMissList list = new NearMissList();
        EmergencyQueue eq = new EmergencyQueue();
        AccidentPriority pq = new AccidentPriority();
        AccidentHash hash = new AccidentHash();
        AlertStack alertStack = new AlertStack();

        int choice;

        do {

            System.out.println("\n===== ROAD SAFETY HUB =====");
            System.out.println("1. Analyze accident severity");
            System.out.println("2. Report near miss location");
            System.out.println("3. Emergency alert system");
            System.out.println("4. Request emergency help");
            System.out.println("5. Process accident severity");
            System.out.println("6. Store accident zone data");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    int arr[] = {5, 2, 8, 1, 9};

                    SearchSort.bubbleSort(arr);

                    System.out.println("Sorted severity levels:");

                    for (int i : arr)
                        System.out.print(i + " ");

                    System.out.println();

                    int pos = SearchSort.binarySearch(arr, 8);

                    System.out.println("Search result index: " + pos);

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter near miss location: ");
                    String loc = sc.nextLine();

                    list.insert(loc);

                    System.out.println("Recorded locations:");
                    list.display();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter emergency alert: ");
                    String alert = sc.nextLine();

                    alertStack.addAlert(alert);

                    alertStack.showRecentAlert();

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter emergency location: ");
                    String eloc = sc.nextLine();

                    eq.addRequest(eloc);
                    eq.handleRequest();

                    break;

                case 5:

                    System.out.print("Enter accident severity (1-10): ");
                    int sev = sc.nextInt();

                    pq.addAccident(sev);
                    pq.handleAccident();

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Enter zone name: ");
                    String zone = sc.nextLine();

                    System.out.print("Enter number of reports: ");
                    int reports = sc.nextInt();

                    hash.addZone(zone, reports);

                    System.out.println("Stored zones:");
                    hash.displayZones();

                    break;

                case 7:
                    System.out.println("Exiting program...");
                    break;
            }

        } while (choice != 7);
    }
}