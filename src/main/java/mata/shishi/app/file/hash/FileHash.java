package mata.shishi.app.file.hash;

import mata.shishi.app.PojaGenerated;

@PojaGenerated
public record FileHash(FileHashAlgorithm algorithm, String value) {}
