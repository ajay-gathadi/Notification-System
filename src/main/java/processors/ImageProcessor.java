package processors;

public class ImageProcessor extends MediaProcessor{
    private int width, height;

    public ImageProcessor(String fileName, long fileSize, int width, int height){
        super(fileName, fileSize);
        this.width = width;
        this.height = height;
    }

    @Override
    public void process() {
        logProcessing();
        if(validateFormat()){
            optimizeForWeb();
            extractMetadata();
            System.out.println("Image processing completed: " + fileName);
        }
    }

    private void extractMetadata() {
        System.out.println("Extracted metadata: " + width + "x" + height + " pixels from image: " + fileName);
    }

    private void optimizeForWeb() {
        System.out.println("Optimizing image for web: " + fileName);
    }

    @Override
    public void compress(int quality) {
        System.out.println("Applying image compression with quality: " + quality + "% to image: " + fileName);
        fileSize = (long) (fileSize * (quality/100.0));
    }

    @Override
    public String generateThumbnail() {
        String thumbnailName = fileName + "_thumb.jpg";
        System.out.println("Generated thumbnail: " + thumbnailName + " for image: " + fileName);
        return thumbnailName;
    }

    @Override
    public boolean validateFormat() {
        return width > 0 && height > 0 && fileSize > 0;
    }
}
