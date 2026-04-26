import static java.lang.Thread.sleep;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws InterruptedException {
    Singleton myinstance = Singleton.getInstance();
    Singleton secondInstance = Singleton.getInstance();
    System.out.println(myinstance == secondInstance);



    AppConfig config = AppConfig.getInstance();
    System.out.println(config.getProperty("db"));

    Logger logger = Logger.getInstance();
    logger.log("This is a new log");
    logger.log("This is another new log");
    Thread.sleep(5);
    logger.log("Final logging exception");
    logger.printLogs();


}
