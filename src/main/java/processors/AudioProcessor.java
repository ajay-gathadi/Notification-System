package processors;

public class AudioProcessor extends MediaProcessor{
    private int duration;
    private int bitRate;

    public AudioProcessor(String fileName, long fileSize, int duration, int bitRate) {
        super(fileName, fileSize);
        this.duration = duration;
        this.bitRate = bitRate;
    }


    @Override
    public void process() {
        logProcessing();
        if(validateFormat()){
            normalizeAudio();
            generateWaveForm();
            System.out.println("Audio processing completed: " + fileName);
        }
    }

    private void generateWaveForm() {
        System.out.println("Generating visual waveform representation for audio: " + fileName);
    }

    private void normalizeAudio() {
        System.out.println("Normalizing audio levels for: " + fileName);
    }

    @Override
    public void compress(int quality) {
        System.out.println("Applying audio compression with quality: " + quality + "% to audio: " + fileName);
        fileSize = (long) (fileSize * (quality / 100.0));
    }

    @Override
    public String generateThumbnail() {
        String waveformName = fileName + "_waveform.png";
        System.out.println("Generated waveform thumbnail: " + waveformName + " for audio: " + fileName);
        return waveformName;
    }

    @Override
    public boolean validateFormat() {
        return duration > 0 && bitRate > 0 && fileSize > 0;
    }
}
