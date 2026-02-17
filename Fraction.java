import java.util.Objects;

public class Fraction extends Number{

    private int nominator;
    private int denominator;

    public Fraction(int nominator, int denominator){
        if (denominator==0){
            throw new IllegalArgumentException("Знаменатель равен 0!");
        } else {
            this.denominator=denominator;
        }
        this.nominator=nominator;
        reduce();
    }

    public int getNominator(){return nominator;}
    public int getDenominator(){return denominator;}
    public void setNominator(int nominator){
        this.nominator=nominator;
    }
    public void setDenominator(int denominator){
        if (denominator<=0){
            throw new IllegalArgumentException("Нельзя менять знаменатель на ноль и меньше");
        } else {
            this.denominator=denominator;
        }
    }

    @Override
    public int intValue() {
        return  nominator/denominator;
    }

    @Override
    public long longValue() {
        return (long) nominator/denominator;
    }

    @Override
    public float floatValue() {
        return (float) nominator/denominator;
    }

    @Override
    public double doubleValue() {
        return (double) nominator/denominator;
    }

    public int min(){
        return Math.min(this.nominator, this.denominator);
    }

    public void reduce(){
        for (int i = min(); i > 1; i-=1){
            if (this.nominator % i ==0 && this.denominator % i == 0){
                this.nominator = this.nominator / i;
                this.denominator = this.denominator /i;
            }
        }
    }

    public Fraction div(Fraction fraction){
        Fraction result = new Fraction(this.nominator * fraction.denominator , this.denominator * fraction.nominator);
        result.reduce();
        return result;
    }

    public void add(Fraction fraction){
        nominator = this.nominator * fraction.denominator + fraction.nominator * this.denominator;
        denominator = fraction.denominator * this.denominator;
    }

    public Fraction sub(Fraction fraction){
        Fraction result = new Fraction(this.nominator * fraction.denominator - fraction.nominator * this.denominator, fraction.denominator * this.denominator);
        result.reduce();
        return result;
    }

    public Fraction mult(Fraction fraction){
        Fraction result = new Fraction(this.nominator * fraction.nominator , this.denominator * fraction.denominator);
        result.reduce();
        return result;
    }

    public Fraction negate(){
        int ch = (-1)*getNominator();
        return new Fraction(ch,getDenominator());
    }

    public boolean isProper() {
        return Math.abs(nominator) < Math.abs(denominator);
    }

    public boolean equals(Fraction fraction){
        Fraction nominator = new Fraction(getNominator(),getDenominator());
        Fraction denominator = new Fraction(fraction.getNominator(),fraction.getDenominator());
        return ((nominator.getNominator() == denominator.getNominator()) && (nominator.getDenominator()==denominator.getDenominator()));
    }

    @Override
    public int hashCode(){
        return Objects.hash(nominator, denominator);
    }

}
