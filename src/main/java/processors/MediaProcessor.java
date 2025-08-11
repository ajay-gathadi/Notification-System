package processors;

public abstract class MediaProcessor {
    protected String fileName;
    protected long fileSize;

    public MediaProcessor(String fileName, long fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    public abstract void process();
    public abstract void compress(int quality);
    public abstract String generateThumbnail();
    public abstract boolean validateFormat();

    public void logProcessing(){
        System.out.println("Processing " +getClass().getSimpleName() + ": " + fileName);
    }
}
