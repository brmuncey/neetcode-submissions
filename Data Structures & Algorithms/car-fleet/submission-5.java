class Solution {
    
    class Car {
        int pos;
        int speed;

        public Car(int pos, int speed){
            this.pos = pos;
            this.speed = speed;
        }
    }

    public int carFleet(int target, int[] position, int[] speed) {
        List<Car> cars = new ArrayList<>();
        for(int i=0; i<speed.length; i++) cars.add(new Car(position[i], speed[i]));
        Collections.sort(cars, (a,b) -> Integer.compare(b.pos, a.pos));
        int count=0;
        double lastFleetTime = 0;
        for(Car c : cars){
            double time = (double)(target - c.pos) / c.speed;
            if(time > lastFleetTime){
                count++;
                lastFleetTime = time;
            }
        }

        return count;
    }
}
