package com.company.app.calcbenefit.service;

import com.company.app.calcbenefit.business.context.CalcbenefitContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface CalcbenefitProcess.
 * 
 * Defines application services for CalcbenefitProcess
 */
public interface CalcbenefitProcess {

	/**
	 * Process operation procedureDivision.
	 * 
	 * PROGRAM-ID.CALCBENEFIT.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void procedureDivision(final CalcbenefitContext ctx, final ExecutionController ctrl);

}
