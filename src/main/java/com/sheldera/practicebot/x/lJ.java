/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.core.BaseBlockPosition
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.core.BlockPosition$MutableBlockPosition
 *  net.minecraft.core.EnumDirection
 *  net.minecraft.core.IPosition
 *  net.minecraft.core.SectionPosition
 *  net.minecraft.tags.TagsBlock
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.ai.attributes.AttributeModifiable
 *  net.minecraft.world.entity.ai.attributes.GenericAttributes
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.entity.monster.EntitySlime
 *  net.minecraft.world.level.ChunkCache
 *  net.minecraft.world.level.IBlockAccess
 *  net.minecraft.world.level.World
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.level.chunk.Chunk
 *  net.minecraft.world.level.pathfinder.PathEntity
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.Pathfinder
 *  net.minecraft.world.level.pathfinder.PathfinderAbstract
 *  net.minecraft.world.level.pathfinder.PathfinderNormal
 *  net.minecraft.world.phys.Vec3D
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lK;
import com.sheldera.practicebot.x.lN;
import com.sheldera.practicebot.x.lQ;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection;
import net.minecraft.core.IPosition;
import net.minecraft.core.SectionPosition;
import net.minecraft.tags.TagsBlock;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.Pathfinder;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.minecraft.world.level.pathfinder.PathfinderNormal;
import net.minecraft.world.phys.Vec3D;

public class lJ
extends NavigationAbstract {
    private boolean bOJ;
    private final AttributeModifiable bOK;
    protected boolean m;
    private boolean bOL;
    protected int f;
    protected Vec3D g = Vec3D.c;
    protected long j;
    protected float l = 0.5f;
    private float bOM = 1.0f;
    private final EntityLiving mob;
    private final lQ mvmt;
    protected lK nodeEvaluator;
    protected PathEntity c;
    private final lN bON;
    private int bOO;
    protected double d;
    private BlockPosition bOP;
    protected int e;
    protected long n;
    protected BaseBlockPosition h = BaseBlockPosition.i;
    protected double k;
    protected long i;

    public lJ(EntityLiving entityLiving, World world) {
        super((EntityInsentient)new EntitySlime(EntityTypes.bp, world), world);
        this.mob = entityLiving;
        this.mvmt = lQ.from((Entity)entityLiving);
        this.bOK = entityLiving.h(GenericAttributes.o);
        this.nodeEvaluator = new lK();
        this.nodeEvaluator.a(true);
        this.bON = new lN(this.nodeEvaluator, gw.MINECRAFT_PATHFINDER_MAXIMUM_VISITED_NODES.asInt());
    }

    public boolean b(PathType pathType) {
        return pathType != PathType.n && pathType != PathType.g && pathType != PathType.p && pathType != PathType.d;
    }

    public boolean p() {
        return this.nodeEvaluator.f();
    }

    protected boolean a(Vec3D vec3D, Vec3D vec3D2) {
        return false;
    }

    public boolean c() {
        return true;
    }

    public boolean canOpenDoors() {
        return this.nodeEvaluator.d();
    }

    public boolean canPassDoors() {
        return this.nodeEvaluator.d();
    }

    protected boolean a() {
        return this.mob.aV() || this.mob.bB() || this.mob.cq();
    }

    public PathEntity a(BlockPosition blockPosition, int n2) {
        BlockPosition.MutableBlockPosition mutableBlockPosition;
        Chunk chunk = this.b.ac().a(SectionPosition.a((int)blockPosition.u()), SectionPosition.a((int)blockPosition.w()));
        if (chunk == null) {
            return null;
        }
        if (chunk.a_(blockPosition).l()) {
            mutableBlockPosition = blockPosition.k().c(EnumDirection.a);
            while (mutableBlockPosition.v() > this.b.K_() && chunk.a_((BlockPosition)mutableBlockPosition).l()) {
                mutableBlockPosition.c(EnumDirection.a);
            }
            if (mutableBlockPosition.v() > this.b.K_()) {
                return this.supercreatePath(mutableBlockPosition.d(), n2);
            }
            mutableBlockPosition.q(blockPosition.v() + 1);
            while (mutableBlockPosition.v() <= this.b.aw() && chunk.a_((BlockPosition)mutableBlockPosition).l()) {
                mutableBlockPosition.c(EnumDirection.b);
            }
            blockPosition = mutableBlockPosition;
        }
        if (!chunk.a_(blockPosition).e()) {
            return this.supercreatePath(blockPosition, n2);
        }
        mutableBlockPosition = blockPosition.k().c(EnumDirection.b);
        while (mutableBlockPosition.v() <= this.b.aw() && chunk.a_((BlockPosition)mutableBlockPosition).e()) {
            mutableBlockPosition.c(EnumDirection.b);
        }
        return this.supercreatePath(mutableBlockPosition.j(), n2);
    }

    public PathEntity a(BlockPosition blockPosition, int n2, int n3) {
        return this.a((Set<BlockPosition>)ImmutableSet.of((Object)blockPosition), 8, false, n2, n3);
    }

    public PathEntity a(Entity entity, int n2) {
        return this.a(entity.dK(), n2);
    }

    public PathEntity a(Set<BlockPosition> set, int n2) {
        return this.a(set, 8, false, n2);
    }

    protected PathEntity a(Set<BlockPosition> set, int n2, boolean bl2, int n3) {
        return this.a(set, n2, bl2, n3, (float)this.bOK.g());
    }

    protected PathEntity a(Set<BlockPosition> set, int n2, boolean bl2, int n3, float f2) {
        int n4;
        if (set.isEmpty() || this.mob.dR() < (double)this.b.K_() || !this.a()) {
            return null;
        }
        if (this.c != null && !this.c.c() && set.contains(this.bOP)) {
            return this.c;
        }
        BlockPosition blockPosition = bl2 ? this.mob.dK().d() : this.mob.dK();
        ChunkCache chunkCache = new ChunkCache(this.b, blockPosition.b(-(n4 = (int)(f2 + (float)n2)), -n4, -n4), blockPosition.b(n4, n4, n4));
        PathEntity pathEntity = this.bON.findPath(chunkCache, this.mob, set, f2, n3, this.bOM);
        if (pathEntity != null && pathEntity.l() != null) {
            this.bOP = pathEntity.l();
            this.bOO = n3;
            this.tg();
        }
        return pathEntity;
    }

    public PathEntity a(Stream<BlockPosition> stream, int n2) {
        return this.a(stream.collect(Collectors.toSet()), 8, false, n2);
    }

    protected Pathfinder a(int n2) {
        return new Pathfinder((PathfinderAbstract)this.nodeEvaluator, n2);
    }

    protected void b(Vec3D vec3D) {
        if (this.e - this.f > 100) {
            float f2 = this.mob.fM() >= 1.0f ? this.mob.fM() : this.mob.fM() * this.mob.fM();
            float f3 = f2 * 100.0f * 0.25f;
            if (vec3D.g(this.g) < (double)(f3 * f3)) {
                this.bOL = true;
                this.n();
            } else {
                this.bOL = false;
            }
            this.f = this.e;
            this.g = vec3D;
        }
        if (this.c != null && !this.c.c()) {
            BlockPosition blockPosition = this.c.g();
            long l2 = this.b.au();
            if (blockPosition.equals((Object)this.h)) {
                this.i += l2 - this.j;
            } else {
                this.h = blockPosition;
                double d2 = vec3D.f(Vec3D.c((BaseBlockPosition)this.h));
                double d3 = this.k = this.mob.fM() > 0.0f ? d2 / (double)this.mob.fM() * 20.0 : 0.0;
            }
            if (this.k > 0.0 && (double)this.i > this.k * 3.0) {
                this.th();
            }
            this.j = l2;
        }
    }

    protected void k() {
        boolean bl2;
        Vec3D vec3D = this.b();
        this.l = this.mob.dF() > 0.75f ? this.mob.dF() / 2.0f : 0.75f - this.mob.dF() / 2.0f;
        BlockPosition blockPosition = this.c.g();
        double d2 = Math.abs(this.mob.dP() - ((double)blockPosition.u() + 0.5));
        double d3 = Math.abs(this.mob.dR() - (double)blockPosition.v());
        double d4 = Math.abs(this.mob.dV() - ((double)blockPosition.w() + 0.5));
        boolean bl3 = bl2 = d2 < (double)this.l && d4 < (double)this.l && d3 < 1.0;
        if (bl2 || this.b(this.c.h().l) && this.e(vec3D)) {
            this.c.a();
        }
        this.b(vec3D);
    }

    protected double a(Vec3D vec3D) {
        BlockPosition blockPosition = BlockPosition.a((IPosition)vec3D);
        return this.b.a_(blockPosition.e()).l() ? vec3D.h : PathfinderNormal.a((IBlockAccess)this.b, (BlockPosition)blockPosition);
    }

    public float q() {
        return this.l;
    }

    public PathfinderAbstract o() {
        return this.nodeEvaluator;
    }

    public PathEntity j() {
        return this.c;
    }

    public PathEntity getPathEntity() {
        return this.c;
    }

    private int tf() {
        if (this.mob.by() && this.p()) {
            int n2 = this.mob.dQ();
            IBlockData iBlockData = this.b.a_(BlockPosition.a((double)this.mob.dP(), (double)n2, (double)this.mob.dV()));
            int n3 = 0;
            do {
                if (!iBlockData.a(Blocks.J)) {
                    return n2;
                }
                iBlockData = this.b.a_(BlockPosition.a((double)this.mob.dP(), (double)(++n2), (double)this.mob.dV()));
            } while (++n3 <= 16);
            return this.mob.dQ();
        }
        return MathHelper.c((double)(this.mob.dR() + 0.5));
    }

    public BlockPosition h() {
        return this.bOP;
    }

    protected Vec3D b() {
        return new Vec3D(this.mob.dP(), (double)this.tf(), this.mob.dV());
    }

    protected boolean hasValidPathType(PathType pathType) {
        if (pathType == PathType.j || pathType == PathType.i) {
            return false;
        }
        return pathType != PathType.b;
    }

    public boolean l() {
        return this.c == null || this.c.c();
    }

    public boolean m() {
        return !this.l();
    }

    public boolean a(BlockPosition blockPosition) {
        BlockPosition blockPosition2 = blockPosition.e();
        return this.b.a_(blockPosition2).s();
    }

    public boolean r() {
        return this.bOL;
    }

    public boolean a(double d2, double d3, double d4, double d5) {
        return this.a(this.a(BlockPosition.a((double)d2, (double)d3, (double)d4), 1), d5);
    }

    public boolean a(Entity entity, double d2) {
        PathEntity pathEntity = this.a(entity, 1);
        return pathEntity != null && this.a(pathEntity, d2);
    }

    public boolean a(PathEntity pathEntity, double d2) {
        if (pathEntity == null) {
            this.c = null;
            return false;
        }
        if (!pathEntity.a(this.c)) {
            this.c = pathEntity;
        }
        if (this.l()) {
            return false;
        }
        this.e();
        if (this.c.e() <= 0) {
            return false;
        }
        this.d = d2;
        Vec3D vec3D = this.b();
        this.f = this.e;
        this.g = vec3D;
        return true;
    }

    public void i() {
        if (this.b.au() - this.n > 20L) {
            if (this.bOP != null) {
                this.c = null;
                this.c = this.a(this.bOP, this.bOO);
                this.n = this.b.au();
                this.m = false;
            }
        } else {
            this.m = true;
        }
    }

    public void g() {
        this.bOM = 1.0f;
    }

    private void tg() {
        this.h = BaseBlockPosition.i;
        this.i = 0L;
        this.k = 0.0;
        this.bOL = false;
    }

    public void setAvoidSun(boolean bl2) {
        this.bOJ = bl2;
    }

    public void a(boolean bl2) {
        this.nodeEvaluator.c(bl2);
    }

    public void e(boolean bl2) {
        this.nodeEvaluator.b(bl2);
    }

    public void setCanPassDoors(boolean bl2) {
        this.nodeEvaluator.a(bl2);
    }

    public void b(float f2) {
        this.bOM = f2;
    }

    public void a(double d2) {
        this.d = d2;
    }

    public boolean b(BlockPosition blockPosition) {
        if (this.m || this.c == null || this.c.c() || this.c.e() == 0) {
            return false;
        }
        PathPoint pathPoint = this.c.d();
        Vec3D vec3D = new Vec3D(((double)pathPoint.a + this.mob.dP()) / 2.0, ((double)pathPoint.b + this.mob.dR()) / 2.0, ((double)pathPoint.c + this.mob.dV()) / 2.0);
        return blockPosition.a((IPosition)vec3D, (double)(this.c.e() - this.c.f()));
    }

    private boolean e(Vec3D vec3D) {
        boolean bl2;
        if (this.c.f() + 1 >= this.c.e()) {
            return false;
        }
        Vec3D vec3D2 = Vec3D.c((BaseBlockPosition)this.c.g());
        if (!vec3D.a((IPosition)vec3D2, 2.0)) {
            return false;
        }
        if (this.a(vec3D, this.c.a((Entity)this.mob))) {
            return true;
        }
        Vec3D vec3D3 = Vec3D.c((BaseBlockPosition)this.c.d(this.c.f() + 1));
        Vec3D vec3D4 = vec3D2.d(vec3D);
        Vec3D vec3D5 = vec3D3.d(vec3D);
        double d2 = vec3D4.h();
        double d3 = vec3D5.h();
        boolean bl3 = d3 < d2;
        boolean bl4 = bl2 = d2 < 0.5;
        if (!bl3 && !bl2) {
            return false;
        }
        Vec3D vec3D6 = vec3D4.d();
        Vec3D vec3D7 = vec3D5.d();
        return vec3D7.b(vec3D6) < 0.0;
    }

    public void n() {
        this.c = null;
    }

    public PathEntity supercreatePath(BlockPosition blockPosition, int n2) {
        return this.a((Set<BlockPosition>)ImmutableSet.of((Object)blockPosition), 8, false, n2);
    }

    protected void supertrimPath() {
        if (this.c == null) {
            return;
        }
        for (int i2 = 0; i2 < this.c.e(); ++i2) {
            PathPoint pathPoint = this.c.a(i2);
            PathPoint pathPoint2 = i2 + 1 < this.c.e() ? this.c.a(i2 + 1) : null;
            IBlockData iBlockData = this.b.a_(new BlockPosition(pathPoint.a, pathPoint.b, pathPoint.c));
            if (!iBlockData.a(TagsBlock.by)) continue;
            this.c.a(i2, pathPoint.a(pathPoint.a, pathPoint.b + 1, pathPoint.c));
            if (pathPoint2 == null || pathPoint.b < pathPoint2.b) continue;
            this.c.a(i2 + 1, pathPoint.a(pathPoint2.a, pathPoint.b + 1, pathPoint2.c));
        }
    }

    public void d() {
        ++this.e;
        if (this.m) {
            this.i();
        }
        if (!this.l()) {
            Vec3D vec3D;
            if (this.a()) {
                this.k();
            } else if (this.c != null && !this.c.c()) {
                vec3D = this.b();
                Vec3D vec3D2 = this.c.a((Entity)this.mob);
                if (vec3D.h > vec3D2.h && !this.mob.aV() && MathHelper.c((double)vec3D.g) == MathHelper.c((double)vec3D2.g) && MathHelper.c((double)vec3D.i) == MathHelper.c((double)vec3D2.i)) {
                    this.c.a();
                }
            }
            if (!this.l()) {
                vec3D = this.c.a((Entity)this.mob);
                this.mvmt.getMoveControl().a(vec3D.g, this.a(vec3D), vec3D.i, this.d);
            }
        }
    }

    private void th() {
        this.tg();
        this.n();
    }

    protected void e() {
        this.supertrimPath();
        if (this.bOJ) {
            if (this.b.k(BlockPosition.a((double)this.mob.dP(), (double)(this.mob.dR() + 0.5), (double)this.mob.dV()))) {
                return;
            }
            for (int i2 = 0; i2 < this.c.e(); ++i2) {
                PathPoint pathPoint = this.c.a(i2);
                if (!this.b.k(new BlockPosition(pathPoint.a, pathPoint.b, pathPoint.c))) continue;
                this.c.b(i2);
                return;
            }
        }
    }
}

