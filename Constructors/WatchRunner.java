class WatchRunner {
    public static void main(String[] args) {

        Watch.theWatchBrandPresent();

        new Watch();

        new Watch(5000);
        new Watch(48, true);
        new Watch(2, 1.8d, 'W');
        new Watch(6655443l, 500, 4500, "Titan");
    }
}
