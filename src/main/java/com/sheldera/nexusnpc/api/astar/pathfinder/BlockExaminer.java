package com.sheldera.nexusnpc.api.astar.pathfinder;

public interface BlockExaminer {
   default BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      return BlockExaminer$StandableState.IGNORE;
   }

   float b(BlockSource var1, PathPoint var2);

   BlockExaminer$PassableState c(BlockSource var1, PathPoint var2);
}
