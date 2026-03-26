
package com.music;

import java.util.List;

public interface PlaylistObserver {
    void updatePlaylist(List<Song> playlist);
}
