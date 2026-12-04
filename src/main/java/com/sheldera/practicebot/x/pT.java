package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;

record pT(pS cFL, int cFM, UUID cFN, Block cFO, Block cFP, BlockFace cFQ, Location cFR, Material cFS, BlockData cFT, BlockData cFU, BlockData cFV) {
   pT(pS cFL, int cFM, UUID cFN, Block cFO, Block cFP, BlockFace cFQ, Location cFR, Material cFS, BlockData cFT, BlockData cFU, BlockData cFV) {
      cFR = cFR == null ? null : cFR.clone();
      cFT = cFT == null ? null : cFT.clone();
      cFU = cFU == null ? null : cFU.clone();
      cFV = cFV == null ? null : cFV.clone();
      this.cFL = cFL;
      this.cFM = cFM;
      this.cFN = cFN;
      this.cFO = cFO;
      this.cFP = cFP;
      this.cFQ = cFQ;
      this.cFR = cFR;
      this.cFS = cFS;
      this.cFT = cFT;
      this.cFU = cFU;
      this.cFV = cFV;
   }

   public Location Ge() {
      return this.cFR == null ? null : this.cFR.clone();
   }

   public BlockData Gf() {
      return this.cFT == null ? null : this.cFT.clone();
   }

   public BlockData Gg() {
      return this.cFU == null ? null : this.cFU.clone();
   }

   public BlockData Gh() {
      return this.cFV == null ? null : this.cFV.clone();
   }

   public pS Gi() {
      return this.cFL;
   }

   public int Gj() {
      return this.cFM;
   }

   public UUID Gk() {
      return this.cFN;
   }

   public Block Gl() {
      return this.cFO;
   }

   public Block Gm() {
      return this.cFP;
   }

   public BlockFace Gn() {
      return this.cFQ;
   }

   public Material Go() {
      return this.cFS;
   }
}
