package de.uka.ilkd.key.rule.conditions;

import org.key_project.logic.LogicServices;
import org.key_project.logic.Name;
import org.key_project.logic.Namespace;
import org.key_project.logic.SyntaxElement;
import org.key_project.logic.op.Function;
import org.key_project.logic.op.Operator;
import org.key_project.logic.op.sv.SchemaVariable;
import org.key_project.logic.sort.Sort;
import org.key_project.prover.rules.VariableCondition;
import org.key_project.prover.rules.instantiation.MatchResultInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.uka.ilkd.key.java.Services;
import de.uka.ilkd.key.ldt.IntegerLDT;
import de.uka.ilkd.key.logic.JTerm;
import de.uka.ilkd.key.logic.NamespaceSet;
import de.uka.ilkd.key.logic.op.JFunction;
import de.uka.ilkd.key.logic.op.JOperatorSV;
import de.uka.ilkd.key.logic.sort.GenericSort;
import de.uka.ilkd.key.rule.inst.GenericSortCondition;
import de.uka.ilkd.key.rule.inst.SVInstantiations;

public final class MetaTypeToSortCondition implements VariableCondition {
   
    private static final Logger LOGGER = LoggerFactory.getLogger(MetaTypeToSortCondition.class);
    private final SchemaVariable exprOrTypeSV;
    private final GenericSort sort;

    public MetaTypeToSortCondition(final JOperatorSV exprOrTypeSV, final GenericSort sort) {
        this.exprOrTypeSV = exprOrTypeSV;
        this.sort = sort;
    }

    @Override
    public MatchResultInfo check(SchemaVariable var, SyntaxElement instCandidate,
        MatchResultInfo matchCond, LogicServices services) {
        LOGGER.info("var = {}, exprOrTypeSV = {}, instCanditate = {}", var, exprOrTypeSV, instCandidate);
        if (var != exprOrTypeSV) {
            return matchCond;
        }
        

        final SVInstantiations inst =
            (SVInstantiations) matchCond.getInstantiations();

        if (instCandidate instanceof JTerm) {
            Operator op = ((JTerm) instCandidate).op();
            if (op instanceof Function) {
                Function func = (Function) op;

                String[] results = func.name().toString().split("\\$");
                if (results.length > 0) {
                    NamespaceSet namespaces = ((Services) services).getNamespaces();
                    Sort targetSort = namespaces.lookupSortOrAlias(new Name(results[results.length-1]));

                    LOGGER.info("targetSort = {}", targetSort);
                    if (targetSort == null) {
                        return null;
                    }

                    return matchCond.setInstantiations(inst.add(
                        GenericSortCondition.createIdentityCondition(sort, targetSort), services)); 
                }

            }
        }

        return null;        
    }

    @Override
    public String toString() {
        return "\\metaType(" + exprOrTypeSV + ", " + sort + ")";
    }

}
