public abstract class Sales implements ISales{
     private final String Brand;
    private final int Sales;

    public Sales(SalesModel model)
    {
        this.Brand = model.ShoeBrand;
        this.Sales = model.BrandSales;
    }

    @Override
    public String getShoeBrand() {
        return Brand;
    }

    @Override
    public int getBrandSales() {
        return Sales;
    }
}
