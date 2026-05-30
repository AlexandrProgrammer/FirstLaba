package org.Parsers;

import org.Base.Mission;

import java.io.File;
import java.io.IOException;

public interface IMissionParser {
    Mission parse(File file) throws IOException;
}