import org.junit.Test;
import org.example.AudiobookPlayback;
import static org.junit.Assert.*;

public class AudiobookPlaybackTests {
    @Test
    public void testSimulateAudiobookPlayback() {
        String expected = "Playing chapter 1\nPlaying chapter 2\nPlaying chapter 3";
        assertEquals(expected,
                org.example.AudiobookPlayback.audiobookPlayback(3)); //positive
        assertEquals("", AudiobookPlayback.audiobookPlayback((0))); //edge
    }
}
