package com.economyadder.api.group;

import com.economyadder.util.ColorUtil;
import lombok.Getter;
import lombok.val;

/**
 * @author INISIANTENOOB
 */
@Getter
public class Group {

    private final String prefix;
    private final String suffix;

    public Group() {
        prefix = "";
        suffix = "";
    }

    public Group(String prefix, String suffix) {
        val coloredPrefix = ColorUtil.colored(prefix);
        if (coloredPrefix.endsWith("  ")) this.prefix = coloredPrefix.replace("  ", " ");
        else if (!coloredPrefix.endsWith(" ")) this.prefix = coloredPrefix + " ";
        else this.prefix = coloredPrefix;

        val coloredSuffix = ColorUtil.colored(suffix);
        if (!coloredSuffix.startsWith(" ")) this.suffix = " " + coloredSuffix;
        else this.suffix = coloredSuffix;
    }

}
