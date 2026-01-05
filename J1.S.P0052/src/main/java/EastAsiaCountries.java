public class EastAsiaCountries extends Country{
    public EastAsiaCountries(String countryCode, String countryName, float totalArea, String CounTryTerrain) {
        super(countryCode, countryName, totalArea);
        this.countryTerrain = CounTryTerrain;
    }
    private String countryTerrain;

    @Override

    public void display() {
        super.display();
        System.out.println("\t" + countryTerrain);
    }

}
