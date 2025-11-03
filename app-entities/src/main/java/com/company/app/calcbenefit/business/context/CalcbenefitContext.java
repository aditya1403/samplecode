package com.company.app.calcbenefit.business.context;
import com.company.app.calcbenefit.business.model.InSalary;
import com.company.app.calcbenefit.business.model.OutBenefit;
import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.rt.jics.context.JicsRuntimeContext;
import com.netfective.bluage.gapwalk.rt.utils.EntityUtils;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier context CalcbenefitContext.
 * 
 * <p>About 'onCode' field, <br>
 * </p>
 * 
 * <p>About 'onChar' field, <br>
 * </p>
 * 
 * <p>About 'inSalary' field, <br>uml entity: com.company.app.calcbenefit.business.model.InSalary
 * <br></p>
 * 
 * <p>About 'outBenefit' field, <br>uml entity: com.company.app.calcbenefit.business.model.OutBenefit
 * <br></p>
 * 
 */
@Component("com.company.app.calcbenefit.business.context.CalcbenefitContext")
@Lazy
@Scope("prototype")
public class CalcbenefitContext extends JicsRuntimeContext {
	
	private InSalary inSalary;
	private OutBenefit outBenefit;

	private List<RecordEntity> recordEntities;

	/**
	 * Default constructor.
	 * @param configuration the datasimplifier configuration
	 */
	public CalcbenefitContext (@Qualifier("CalcbenefitContextConfiguration") Configuration configuration) {
		super(configuration);
		
		initLinkage(configuration);
		
	}
	
	

	/**
	 * Getter for inSalary.
	 * @return the inSalary
	 */
	public InSalary getInSalary() {
		return this.inSalary;
	}

	/**
	 * Setter for inSalary.
	 * @param reference the new value for inSalary
	 */
	public void setInSalary(RangeReference reference) {
		this.inSalary.setBytes(reference.getBytes());
	}

	/**
	 * Getter for outBenefit.
	 * @return the outBenefit
	 */
	public OutBenefit getOutBenefit() {
		return this.outBenefit;
	}

	/**
	 * Setter for outBenefit.
	 * @param reference the new value for outBenefit
	 */
	public void setOutBenefit(RangeReference reference) {
		this.outBenefit.setBytes(reference.getBytes());
	}

	@Override 
	public void cleanUp(){
	}

	@Override
	protected void doReset() {
		cleanUp();
	    // reset the working
	}

	
	private void initLinkage(Configuration configuration) {
		inSalary = new InSalary(configuration, EntityUtils.getUnlinkedRecord());
		outBenefit = new OutBenefit(configuration, EntityUtils.getUnlinkedRecord());
	
	}

	@Override
	public String toString(){
		StringBuilder toSB = new StringBuilder("\nCalcbenefitContext:\n");
		if(!this.recordEntities.isEmpty()){
			this.recordEntities.forEach(e -> toSB.append(e.getClass().getSimpleName()).append(" : [").append(e.toString()).append("]\n"));
		}
		toSB.append("InSalary : [").append(inSalary.toString()).append("]\n");
		toSB.append("OutBenefit : [").append(outBenefit.toString()).append("]\n");
		return toSB.toString();
	}

}
