
package com.company.app.calcbenefit.service.impl;

import com.company.app.calcbenefit.business.context.CalcbenefitContext;
import com.company.app.calcbenefit.service.CalcbenefitProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.utils.ArgUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class CalcbenefitProcessImpl
 * 
 * Defines application services for CalcbenefitProcess
 * @see CalcbenefitProcess
 */
@Service("com.company.app.calcbenefit.service.CalcbenefitProcess")
@Lazy

public class CalcbenefitProcessImpl implements CalcbenefitProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(CalcbenefitProcessImpl.class);


	/**
	 * Process operation procedureDivision.
	 * 
	 * PROGRAM-ID.CALCBENEFIT.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void procedureDivision(final CalcbenefitContext ctx, final ExecutionController ctrl) {
		ctx.getInSalary().bind(ArgUtils.get(ctx, 0));
		ctx.getOutBenefit().bind(ArgUtils.get(ctx, 1));
		if (NumberUtils.gt(ctx.getInSalary().getInSalaryReference(), 70000)) {
			ctx.getOutBenefit().setOutBenefit(3000);
		} else {
			if (NumberUtils.gt(ctx.getInSalary().getInSalaryReference(), 60000)) {
				ctx.getOutBenefit().setOutBenefit(2000);
			} else {
				ctx.getOutBenefit().setOutBenefit(1000);
			}
			if (!(ctx.isMainProgram())) {
				return;
			} 
		}
	}

}
