package practice;

import java.util.*;

/**
 * =============================================================================
 * RANDOMIZED REAL-WORLD DOMAIN ENGINEERING PRACTICE SUITE
 * =============================================================================
 * 
 * Instructions:
 * Read the business domain requirement and return contract for each class.
 * You are free to choose, declare, and initialize your own data structures
 * (custom nodes/arrays or java.util collections) inside each class.
 * 
 * Implement all method stubs to satisfy the specified requirements.
 */
public class DataStructuresRealWorldPracticeSuite {

    // =========================================================================
    // DOMAIN MODEL CLASSES
    // =========================================================================
    public static class Patient {
        private final String patientId;
        private final String name;

        public Patient(String patientId, String name) {
            this.patientId = patientId;
            this.name = name;
        }

        public String getPatientId() { return patientId; }
        public String getName() { return name; }
    }

    public static class Flight {
        private final String flightNumber;
        private final double fuelRemainingLitres;

        public Flight(String flightNumber, double fuelRemainingLitres) {
            this.flightNumber = flightNumber;
            this.fuelRemainingLitres = fuelRemainingLitres;
        }

        public String getFlightNumber() { return flightNumber; }
        public double getFuelRemainingLitres() { return fuelRemainingLitres; }
    }

    public static class CargoItem {
        private final String itemId;
        private final double weightKg;

        public CargoItem(String itemId, double weightKg) {
            this.itemId = itemId;
            this.weightKg = weightKg;
        }

        public String getItemId() { return itemId; }
        public double getWeightKg() { return weightKg; }
    }

    // =========================================================================
    // PROBLEM 1: RIDESHARE DRIVER TRACKER
    // Domain: Rideshare dispatch platform tracking nearby active driver IDs.
    // =========================================================================
    public static class RideshareDriverTracker {

        List<Integer> drivers = new ArrayList<>();// Why Interger (not int?) Why should we prefer List instead of ArrayList as type?

        /**
         * Registers a driver ID into the active tracking buffer.
         */
        public void registerDriver(int driverId) {
            drivers.add(driverId);
        }

        /**
         * Retrieves the driver ID stored at the specified position index.
         * Throws IndexOutOfBoundsException if index is invalid (index < 0 || index >= activeDriverCount()).
         */
        public int getDriverAt(int index) {
            if (index < 0 || index >= activeDriverCount()) {
                throw new IndexOutOfBoundsException("Not a valid index");
            }
            return drivers.get(index);
        }

        /**
         * Unregisters and removes a driver ID at the specified position index.
         * Throws IndexOutOfBoundsException if index is invalid.
         */
        public void unregisterDriverAt(int index) {
            drivers.remove(index);
        }

        /**
         * Returns the total number of currently active drivers.
         */
        public int activeDriverCount() {
            return drivers.size();
        }
    }

    // =========================================================================
    // PROBLEM 2: CRYPTO PRICE VOLATILITY ANALYZER
    // Domain: Crypto trading terminal monitoring rapid market movements.
    // =========================================================================
    public static class CryptoPriceVolatilityAnalyzer {

        /**
         * Returns the maximum price sum across any contiguous K-second interval.
         * Throws IllegalArgumentException if k <= 0 or k > prices.size().
         */
        public int maxPriceSumInWindow(List<Integer> prices, int k) {
            if (k <= 0 || k > prices.size()) {
                throw new IllegalArgumentException("k should be in prices list range list");
            }
            int sumSoFar = 0;
            int result = 0;
            for (int i = 0; i < k; i++) {
                sumSoFar += prices.get(i);
            }
            result = sumSoFar;
            for (int i = k; i < prices.size(); i++) {
                sumSoFar += (prices.get(i) - prices.get(i - k));
                result = Math.max(sumSoFar, result);
            }

            return result;
        }

        public int maxPriceInWindowSum(List<Integer> prices, int k) {
            if (k <= 0 || k > prices.size()) {
                throw new IllegalArgumentException("k should be in prices list range list");
            }
            int sum = 0;
            Queue<Integer> windowMax = new ArrayDeque<>();
            for (int i = 0; i < k; i++) {
                while (!windowMax.isEmpty() && prices.get(windowMax.peek()) < prices.get(i)) { // can we replace this while loop?
                    windowMax.remove();
                }
                windowMax.add(i);
            }
            sum += prices.get(windowMax.peek());
            
            for (int i = k; i < prices.size(); i++) {
                // Check if the queue has any stale element (if any there, it'll be just head)
                if (windowMax.peek() < i - k + 1) {
                    windowMax.remove();
                }

                while (!windowMax.isEmpty() && prices.get(windowMax.peek()) < prices.get(i)) { // can we replace this while loop?
                    windowMax.remove();
                }
                windowMax.add(i);
                System.out.println(windowMax);
                sum += prices.get(windowMax.peek());
            }
            return sum;// Instead of reporting this in one single sum... we could return an result vector
        }// my current implementation works for maximum price in window and then summed to...not for maximum price sum in window k... 

        /**
         * Returns the length of the shortest contiguous interval whose total volume sum is >= targetVolume.
         * Returns 0 if targetVolume is never reached.
         */
        public int shortestDurationToReachTargetVolume(List<Integer> volumes, int targetVolume) {
            if (volumes.size() < 1) {
                System.out.println("Please provide the correct volumes list");
                return 0;
            } else if (volumes.size() == 1) {
                if (volumes.get(0) < targetVolume) {
                    System.out.println("Please provide valid argument");
                    return 0;
                }
                else return 1;
            }
            int start = 0; end = 1;
            int sumSofar = 0;
            int result;
            while (start < end) {
                sumSofar += (volumes.get(end) - volumes.get(start));
                if (sumSofar >= targetVolume) {
                    result = Math.min(end - start + 1, result);
                    // now minimise the sub-array
                    while (sumSofar >= targetVolume) {
                        start++;
                        sumSofar += (volumes.get(end) - volumes.get(start));
                    }
                }
                end++;
            }
            return 0;
        }
    }

    // =========================================================================
    // PROBLEM 3: GENOMIC DNA SEQUENCE VALIDATOR
    // Domain: Genome sequencing software analyzing strand symmetry.
    // =========================================================================
    public static class GenomicDNAValidator {

        /**
         * Returns true if alphanumeric nucleotide characters read identically forwards and backwards (case-insensitive); false otherwise or if null.
         */
        public boolean isSymmetricalStrand(String dnaSequence) {
            // TODO
            return false;
        }
    }

    // =========================================================================
    // PROBLEM 4: LIVE STREAM CHAT EMOTE FILTER
    // Domain: Media streaming chat moderator.
    // =========================================================================
    public static class StreamChatFilter {

        /**
         * Returns length of longest contiguous chat stream segment containing no duplicate characters.
         */
        public int longestUniqueEmoteSequence(String chatStream) {
            // TODO
            return 0;
        }
    }

    // =========================================================================
    // PROBLEM 5: GIT COMMIT ROLLBACK MANAGER
    // Domain: Version control system undo history.
    // =========================================================================
    public static class GitCommitRollbackManager {

        /**
         * Records a new commit hash onto the rollback history.
         */
        public void commit(String commitHash) {
            // TODO
        }

        /**
         * Undoes and returns the most recent commit hash.
         * Throws NoSuchElementException if commit history is empty.
         */
        public String rollbackLatestCommit() {
            // TODO
            return null;
        }

        /**
         * Returns the most recent commit hash without removing it, or null if empty.
         */
        public String peekCurrentCommit() {
            // TODO
            return null;
        }

        /**
         * Returns total number of active commits in history.
         */
        public int totalCommits() {
            // TODO
            return 0;
        }
    }

    // =========================================================================
    // PROBLEM 6: HOSPITAL EMERGENCY ROOM TRIAGE
    // Domain: Emergency room patient check-in dispatcher.
    // =========================================================================
    public static class HospitalTriageQueue {

        /**
         * Adds a patient to the arrival-order check-in queue.
         */
        public void checkInPatient(Patient patient) {
            // TODO
        }

        /**
         * Removes and returns the next patient due for treatment based on arrival order, or null if queue is empty.
         */
        public Patient callNextPatient() {
            // TODO
            return null;
        }

        /**
         * Returns current count of waiting patients.
         */
        public int waitingPatientCount() {
            // TODO
            return 0;
        }
    }

    // =========================================================================
    // PROBLEM 7: SINGLE SIGN-ON (SSO) SESSION DE-DUPLICATOR
    // Domain: Authentication server guarding active sessions.
    // =========================================================================
    public static class UserSessionDeDuplicator {

        /**
         * Activates a user session ID. Returns true if session was newly activated; false if it was already active.
         */
        public boolean activateSession(String sessionId) {
            // TODO
            return false;
        }

        /**
         * Returns true if session ID is currently active; false otherwise.
         */
        public boolean isSessionActive(String sessionId) {
            // TODO
            return false;
        }
    }

    // =========================================================================
    // PROBLEM 8: AIR TRAFFIC CONTROL EMERGENCY DISPATCHER
    // Domain: Flight tower prioritizing emergency landings.
    // =========================================================================
    public static class AirTrafficEmergencyDispatcher {

        /**
         * Registers a flight into the emergency landing dispatcher.
         */
        public void registerFlight(Flight flight) {
            // TODO
        }

        /**
         * Removes and clears the flight with the lowest remaining fuel for immediate landing, or null if empty.
         */
        public Flight landNextFlight() {
            // TODO
            return null;
        }

        /**
         * Returns total count of flights currently waiting to land.
         */
        public int inFlightCount() {
            // TODO
            return 0;
        }
    }

    // =========================================================================
    // PROBLEM 9: WAREHOUSE CARGO WEIGHT INDEXER
    // Domain: Supply chain logistics searching cargo by weight ranges.
    // =========================================================================
    public static class WarehouseCargoWeightIndexer {

        /**
         * Catalogs a cargo item indexed by its weight.
         */
        public void catalogItem(CargoItem item) {
            // TODO
        }

        /**
         * Returns list of cargo items whose weight falls in [minWeight, maxWeight] inclusive.
         */
        public List<CargoItem> getItemsInWeightRange(double minWeight, double maxWeight) {
            // TODO
            return new ArrayList<>();
        }
    }

    // =========================================================================
    // PROBLEM 10: MEDIA STREAM CDN CHUNK CACHE
    // Domain: Video CDN caching stream chunks with LRU eviction.
    // =========================================================================
    public static class MediaStreamChunkCache {
        private final int maxCapacity;

        public MediaStreamChunkCache(int maxCapacity) {
            this.maxCapacity = maxCapacity;
        }

        /**
         * Stores a video chunk payload. Automatically evicts the least recently accessed chunk when maxCapacity is exceeded.
         */
        public void cacheChunk(String chunkId, byte[] payload) {
            // TODO
        }

        /**
         * Retrieves video chunk payload for chunkId and marks it recently accessed, or null if missing/evicted.
         */
        public byte[] getChunk(String chunkId) {
            // TODO
            return null;
        }

        /**
         * Returns current count of cached chunks.
         */
        public int cachedChunkCount() {
            // TODO
            return 0;
        }
    }

    // =========================================================================
    // PROBLEM 11: MARKDOWN TAG & SYNTAX VALIDATOR
    // Domain: Text editor parser verifying nested tag/bracket syntax.
    // =========================================================================
    public static class MarkdownSyntaxValidator {

        /**
         * Returns true if all brackets ('()', '{}', '[]') in text are closed in valid matching nested order; false otherwise.
         */
        public boolean isSyntaxBalanced(String text) {
            // TODO
            return false;
        }
    }

    // =========================================================================
    // PROBLEM 12: STOCK MARKET BREAKOUT TRACKER
    // Domain: High-frequency trading monitoring next price breakout day.
    // =========================================================================
    public static class StockMarketBreakoutTracker {

        /**
         * Returns array where index i contains the index of the next day with a strictly higher stock price, or -1 if none.
         */
        public int[] findNextBreakoutDay(int[] stockPrices) {
            // TODO
            return new int[0];
        }
    }

    // =========================================================================
    // PROBLEM 13: IOT WEATHER STATION PEAK TEMPERATURE MONITOR
    // Domain: IoT station monitoring peak temperatures in sliding K-reading windows.
    // =========================================================================
    public static class IoTWeatherStationMonitor {

        /**
         * Returns array containing maximum temperature reading for every sliding window of size K.
         */
        public int[] getPeakTemperaturesInWindow(int[] temperatures, int k) {
            // TODO
            return new int[0];
        }
    }
}
