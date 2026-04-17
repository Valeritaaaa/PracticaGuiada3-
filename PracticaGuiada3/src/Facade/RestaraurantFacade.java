package Facade;

public class RestaraurantFacade {
    KitchendService kitchendService; 
    TableService tableService; 
    BilService bilService; 
    NotificationService notificationService; 

    
    public RestaraurantFacade() {
        this.kitchendService =  new KitchendService();
        this.tableService = new TableService();
        this.bilService = new BilService();
        this.notificationService = new NotificationService();
    }


    public void makeOrder(String costumer, String order){
        tableService.verificateTableAvailable(); 
        kitchendService.registerOrder(order);
        bilService.generateBil(costumer, order);
        notificationService.sendNotification(costumer);

    }
}
