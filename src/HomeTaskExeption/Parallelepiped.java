package HomeTaskExeption;

public class Parallelepiped {
        private int length;
        private int width;
        private int height;

        public Parallelepiped(int length, int width, int height) {
            if (length <= 0 || width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Сан 0 дон чон болушу керек!");
            }
            this.length = length;
            this.width = width;
            this.height = height;
        }

        public int getArea() {
            return 2 * ((height * length) + (length * width) + (height * width));
        }

        public int getVolume() {
            return length * width * height;
        }

}
