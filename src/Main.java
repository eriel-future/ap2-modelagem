import domain.Product;
import domain.ProductLink;
import infrastructure.Crawler;
import service.ProductService;

public class Main {

    public static void main(String[] args) {

        ProductService productService = new ProductService();

        Product produto = new Product("SKU", "asas", 2f);

        produto.setPrice(3f);
        produto.setPrice(4f);

        productService.create(produto);

        Product product = new Product(
                "PS5",
                "PlayStation 5",
                0f
        );

        product.addLink(
                new ProductLink(
                        "Amazon",
                        "https://amazon.com"
                )
        );

        product.addLink(
                new ProductLink(
                        "Kabum",
                        "https://kabum.com"
                )
        );

        productService.create(product);

        Crawler crawler = new Crawler();

        Float menorPreco = Float.MAX_VALUE;
        String melhorLoja = "";

        for (ProductLink link : product.getLinks()) {

            Float preco = crawler.getPrice(
                    link.getUrl()
            );

            System.out.println(
                    link.getStore() + ": R$ " + preco
            );

            if (preco < menorPreco) {
                menorPreco = preco;
                melhorLoja = link.getStore();
            }
        }

        System.out.println("\nMenor preço encontrado:");

        System.out.println(
                melhorLoja + ": R$ " + menorPreco
        );
    }
}