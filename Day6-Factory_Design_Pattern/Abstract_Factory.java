import java.util.Scanner;

interface Upload {
    public void upload(String urlPath);
}

interface Queue {
    public void makeQueue();
}

class UploadToS3 implements  Upload {
    @Override
    public void upload(String urlPath){
        System.out.println("Your Object Upload to aws s3 " +urlPath);
    }
}

class UploadToAzure implements Upload{
    @Override 
    public void upload(String urlPath){
        System.out.println("Your Object Upload to Azure " +urlPath);
    }
}

class AwsQueueService implements Queue{
    @Override 
    public void makeQueue(){
        System.out.println("Aws Help To Provid Queue Service");
    }
}

class AzureQueueService implements Queue{
    @Override 
    public void makeQueue(){
        System.out.println("Azure Help to Provide Queue Service");
    }
}


interface UploadQueueService{
    public Upload uploadObject();
    public Queue queueService();
}

class AwsServiceFactory implements  UploadQueueService{
    public Upload uploadObject(){
        return new UploadToS3();
    }

    public Queue queueService(){
        return new AwsQueueService();
    }
}

class AzureServiceFactory implements  UploadQueueService{
    public Upload uploadObject(){
        return new UploadToAzure();
    }

    public Queue queueService(){
        return new AzureQueueService();
    }
}

class CloudFactoryProvider{
    public static UploadQueueService getFactory(String cloud){
        if(cloud.equalsIgnoreCase("aws")){
            return new AwsServiceFactory();
        }else if(cloud.equalsIgnoreCase("azure")){
            return new AzureServiceFactory();
        }else{
            System.out.println("Invalid Cloud type!");
            return null;
        }
    }
}

class Abstract_Factory{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Provide Your Cloud Factory : ");
        String cloud = sc.next();

        UploadQueueService factory = CloudFactoryProvider.getFactory(cloud);
        Upload uploadService = factory.uploadObject();
        uploadService.upload("/adljald/aldfjaljd");

        Queue queueService = factory.queueService();
        queueService.makeQueue();
        
    }
}