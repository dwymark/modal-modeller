package com.danielwymark.cmmodels.model;

import com.danielwymark.cmmodels.core.constraints.ConstraintUtil;
import com.danielwymark.cmmodels.core.model.PointedModel;
import com.danielwymark.cmmodels.core.model.TreeGenerator;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TreeGeneratorTest {

    @Test
    public void generatedModelsAreValidTrees() {
        var generator = new TreeGenerator();
        List<PointedModel> trees = generator.generate().limit(50).collect(Collectors.toList());

        for (PointedModel tree : trees) {
            Assert.assertTrue(
                    "Generated model " + tree.modelNumber() + " should satisfy tree constraint",
                    ConstraintUtil.isTree(tree, tree.getPointedWorld())
            );
        }
    }

    @Test
    public void generatesCorrectCountsPerSize() {
        // For n nodes, there are (n-1)! labeled rooted trees
        // n=1: 0! = 1 tree
        // n=2: 1! = 1 tree
        // n=3: 2! = 2 trees
        // n=4: 3! = 6 trees
        // n=5: 4! = 24 trees
        // Total for n <= 5: 1 + 1 + 2 + 6 + 24 = 34

        var generator = new TreeGenerator();
        List<PointedModel> trees = generator.generate().limit(34).collect(Collectors.toList());

        int[] countsBySize = new int[6];
        for (PointedModel tree : trees) {
            int size = tree.getNumWorlds();
            if (size < countsBySize.length) {
                countsBySize[size]++;
            }
        }

        Assert.assertEquals("1-world trees", 1, countsBySize[1]);
        Assert.assertEquals("2-world trees", 1, countsBySize[2]);
        Assert.assertEquals("3-world trees", 2, countsBySize[3]);
        Assert.assertEquals("4-world trees", 6, countsBySize[4]);
        Assert.assertEquals("5-world trees", 24, countsBySize[5]);
    }

    @Test
    public void generatesUniqueModels() {
        var generator = new TreeGenerator();
        List<PointedModel> trees = generator.generate().limit(34).collect(Collectors.toList());

        // Check uniqueness by model number
        Set<String> modelNumbers = new HashSet<>();
        for (PointedModel tree : trees) {
            String modelNum = tree.modelNumber();
            Assert.assertFalse(
                    "Duplicate model generated: " + modelNum,
                    modelNumbers.contains(modelNum)
            );
            modelNumbers.add(modelNum);
        }
    }

    @Test
    public void firstFewTreesAreCorrect() {
        var generator = new TreeGenerator();
        List<PointedModel> trees = generator.generate().limit(10).collect(Collectors.toList());

        // Tree 0: single node (1w0,0)
        Assert.assertEquals("(1w0,0)", trees.get(0).modelNumber());

        // Tree 1: 2 nodes, 0->1 (2w2,0)
        Assert.assertEquals("(2w2,0)", trees.get(1).modelNumber());

        // Tree 2: 3 nodes, star: 0->1, 0->2 (3w10,0) - binary: 010 001 000 = 010001000 reversed reading
        // Actually: bit 0,1 set (0->1), bit 0,2 set (0->2)
        // Row 0: bits 1,2 set = 110 = 6 in first 3 bits
        // Full encoding: row0=[0,1,2 accessible], row1=[], row2=[]
        // 0->1 means bit at position 0*3+1=1
        // 0->2 means bit at position 0*3+2=2
        // So bits 1 and 2 are set: 0b110 = 6
        Assert.assertEquals("(3w6,0)", trees.get(2).modelNumber());

        // Tree 3: 3 nodes, chain: 0->1, 1->2
        // 0->1 means bit 1
        // 1->2 means bit at position 1*3+2=5
        // bits 1 and 5: 0b100010 = 34
        Assert.assertEquals("(3w34,0)", trees.get(3).modelNumber());
    }

    @Test
    public void rootIsAlwaysWorld0() {
        var generator = new TreeGenerator();
        List<PointedModel> trees = generator.generate().limit(50).collect(Collectors.toList());

        for (PointedModel tree : trees) {
            Assert.assertEquals(
                    "Root should always be world 0",
                    0,
                    tree.getPointedWorld().index()
            );
        }
    }
}
