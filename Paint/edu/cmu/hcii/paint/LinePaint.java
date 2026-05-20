package edu.cmu.hcii.paint;
import java.awt.*;

/**
 * LinePaint draws a straight line between the first and last recorded points.
 * Only the start and end points matter — all intermediate drag points are ignored.
 */
public class LinePaint extends PaintObject {

    private Point start;
    private Point end;

    public LinePaint() {}

    @Override
    public void define(Point[] points) {
        start = points[0];
        end   = points[points.length - 1];
    }

    @Override
    public double getStartX() { return start.getX(); }

    @Override
    public double getStartY() { return start.getY(); }

    @Override
    public double getEndX() { return end.getX(); }

    @Override
    public double getEndY() { return end.getY(); }

    @Override
    public Rectangle getBoundingBox() {
        int x = (int) Math.min(start.getX(), end.getX());
        int y = (int) Math.min(start.getY(), end.getY());
        int w = (int) Math.abs(end.getX() - start.getX());
        int h = (int) Math.abs(end.getY() - start.getY());
        return new Rectangle(x, y, w, h);
    }

    @Override
    public void paint(Graphics2D g) {
        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(color);
        g.drawLine((int) start.getX(), (int) start.getY(),
                   (int) end.getX(),   (int) end.getY());
        g.setStroke(oldStroke);
    }

}
