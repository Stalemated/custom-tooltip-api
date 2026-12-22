package com.stalemated.customtooltips.core.frame;

enum FrameAlignment {
    START {
        @Override
        int place(int start, int size, int pieceSize) {
            return start;
        }
    },
    CENTER {
        @Override
        int place(int start, int size, int pieceSize) {
            return start + (size - pieceSize) / 2;
        }
    },
    END {
        @Override
        int place(int start, int size, int pieceSize) {
            return start + size - pieceSize;
        }
    };

    abstract int place(int start, int size, int pieceSize);
}
