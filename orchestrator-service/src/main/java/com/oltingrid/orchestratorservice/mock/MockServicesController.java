//package com.oltingrid.orchestratorservice.mock;
//
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/mock")
//public class MockServicesController {
//
//    private static final List<String> PRODUSE = Arrays.asList(
//            "Ruj rosu", "Crema hidratanta", "Sampon revitalizant", "Gel de dus", "Ser anti-aging",
//            "Fond de ten", "Balsam de buze", "Demachiant", "Crema de fata", "Creion dermatograf"
//    );
//
//    private static final List<String> PRODUCATORI = Arrays.asList(
//            "Maybelline", "Nivea", "Head & Shoulders", "Dove", "Clinique",
//            "Chanel", "Bioderma", "Sephora", "Estee Lauder", "Rimmel"
//    );
//
//    private static final List<String> TARI = Arrays.asList(
//            "SUA", "Germania", "UK", "Franta", "Italia"
//    );
//
//    private static final List<String> MAGAZINE = Arrays.asList(
//            "Magazin Universitate", "Magazin Mall Vitan", "Magazin Iulius Mall", "Magazin City Park"
//    );
//
//    private static final List<String> ORASE = Arrays.asList(
//            "Bucuresti", "Cluj-Napoca", "Constanta", "Timisoara"
//    );
//
//    @GetMapping("/produse/{id}")
//    public Map<String, Object> getProdus(@PathVariable int id) {
//        Random rand = new Random(id);
//
//        Map<String, Object> result = new HashMap<>();
//        result.put("idProdus", id);
//        result.put("denumire", PRODUSE.get(rand.nextInt(PRODUSE.size())));
//        result.put("pretVanzare", 20.0 + rand.nextInt(150));  // Prices between 20 and 170
//        result.put("producatorNume", PRODUCATORI.get(rand.nextInt(PRODUCATORI.size())));
//        result.put("taraOrigine", TARI.get(rand.nextInt(TARI.size())));
//        return result;
//    }
//
//    @GetMapping("/magazine/{id}")
//    public Map<String, Object> getMagazin(@PathVariable int id) {
//        Random rand = new Random(id);
//
//        Map<String, Object> result = new HashMap<>();
//        result.put("idMagazin", id);
//        result.put("nume", MAGAZINE.get(rand.nextInt(MAGAZINE.size())));
//        result.put("adresa", "Strada " + (char) ('A' + rand.nextInt(26)) + " nr. " + (rand.nextInt(100) + 1));
//        result.put("oras", ORASE.get(rand.nextInt(ORASE.size())));
//        return result;
//    }
//
//    @GetMapping("/stoc/magazin/{idMagazin}")
//    public List<Map<String, Object>> getStockForMagazin(@PathVariable int idMagazin) {
//        Random rand = new Random(idMagazin);
//
//        List<Map<String, Object>> list = new ArrayList<>();
//        int productsInStock = 5 + rand.nextInt(6);  // Between 5 and 10 products
//
//        for (int i = 1; i <= productsInStock; i++) {
//            Map<String, Object> s = new HashMap<>();
//            s.put("idProdus", i);
//            s.put("idMagazin", idMagazin);
//            s.put("cantitate", 10 + rand.nextInt(50));  // Quantity between 10 and 60
//            list.add(s);
//        }
//        return list;
//    }
//}
