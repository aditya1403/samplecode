package com.company.app.mainetl.service;

import com.company.app.mainetl.business.context.MainetlContext;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;

/**
 * Interface MainetlProcess.
 * 
 * Defines application services for MainetlProcess
 */
public interface MainetlProcess {

	/**
	 * Process operation begin.
	 * 
	 * PROGRAM-ID.MAINETL.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	void begin(final MainetlContext ctx, final ExecutionController ctrl);

}
