package practice24.z1;

public class ComplexNumber {
    private double real;
    private double imaginary;

    private ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() { return real; }
    public double getImaginary() { return imaginary; }

    @Override
    public String toString() {
        return real + " + " + imaginary + "i";
    }

    public static ComplexNumber create(String realStr, String imagStr) throws NumberFormatException {
        if (realStr == null || imagStr == null || realStr.trim().isEmpty() || imagStr.trim().isEmpty()) {
            throw new NumberFormatException("Значения действительной и мнимой части не могут быть пустыми или null");
        }
        try {
            double real = Double.parseDouble(realStr.trim());
            double imag = Double.parseDouble(imagStr.trim());
            return new ComplexNumber(real, imag);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Неверный формат числа: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            ComplexNumber cn = ComplexNumber.create("3.5", "-2.1");
            System.out.println("Создано комплексное число: " + cn);

            ComplexNumber invalid = ComplexNumber.create("abc", "5");
        } catch (NumberFormatException e) {
            System.err.println("Ошибка создания: " + e.getMessage());
        }
    }
}
